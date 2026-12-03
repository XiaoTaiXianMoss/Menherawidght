# 代码审查报告 · MenheraWidget v3.0 (versionCode 23)

> 审查对象：apktool 反编译工程（smali 源码），约 100 个文件
> 审查范围：AndroidManifest.xml、全部 26 个 smali 文件、res/（layout / xml / values / anim / drawable）、assets、apktool.yml
> 审查日期：2026-12-03

---

## 一、整体健康度评估：B-（约 78 / 100）

| 维度 | 评价 |
|---|---|
| 功能闭环 | 高。README 宣称的功能全部有对应实现，未发现死代码或永远走不到的分支 |
| 架构 | 中下。核心 Provider 单文件 1500+ 行 smali，渲染 / 闹钟 / 轮播 / 点击 / 尺寸计算全部集中在一个类 |
| 边界处理 | 中。精确闹钟有降级路径，但 widget 删除、备份恢复场景完全未处理 |
| 交互完成度 | 中。交互路径齐全，但拖拽状态不记忆、无选择器预览图、无障碍缺失 |
| 可维护性 | 差。反编译产物天然难维护：`a.smali` / `b.smali` 命名、accessor 桥接、零注释、smali 内硬编码中文 |

## 二、问题清单（按严重程度分级）

### 🔴 严重

**1. widget 删除后配置泄漏，无 `onDeleted` / `onRestored`**
- 位置：`smali/com/menhera/widget/MenheraBaseWidgetProvider.smali`（仅实现 `onDisabled`，L1157）
- 影响：每个小组件的 index / showTime / timeColor / edit 等键随删除永久残留在 SharedPreferences；`allowBackup="true"`（AndroidManifest.xml:5）+ 无 `onRestored` → 换机 / 备份恢复后 widget ID 重新分配，旧配置全部对不上号，表情配置静默重置为默认。

**2. 无选择器预览图**
- 位置：`res/xml/menhera_time_widget_info.xml:2`、`res/xml/menhera_plain_widget_info.xml:2` 均无 `previewImage`（v28 也没有 `previewLayout`）
- 影响：桌面选择器中显示的是 initialLayout 的默认渲染（TextClock 显示基准值），观感差，直接影响添加转化。这是对外观出卖影响最大的缺口。

**2b. PendingIntent 缺少 MUTABLE / IMMUTABLE 标志（疑似 S+ 添加小组件失效根因）**
- 位置：`MenheraBaseWidgetProvider.smali` 的 `flag()`（约 L280-298）：API 23+ 使用 `FLAG_UPDATE_CURRENT | FLAG_CANCEL_CURRENT`（0x0C000000），更早版本仅 `FLAG_UPDATE_CURRENT`
- 影响：targetSdk 34 下，Android 12+ 系统要求创建 PendingIntent 必须显式指定 `FLAG_IMMUTABLE` 或 `FLAG_MUTABLE`，否则抛 IllegalArgumentException → 添加小组件 / 点按表情 / 齿轮全部失效。assets/README.md v2.8 记录声称"FLAG_IMMUTABLE 按系统版本条件使用"，但 v3.0 的 smali 中未体现（可能为后续补丁回退丢失）。
- 建议：`flag()` 改为 `FLAG_UPDATE_CURRENT | FLAG_IMMUTABLE`（API 23+），修复后需在 Android 12+ 真机回归。

### 🟡 中等

**3. 走时三轨机制的设计权衡与残留风险**
- 位置：`MenheraBaseWidgetProvider.smali:962-1074`（TICK / CYCLE 闹钟调度）、L552-604（SimpleDateFormat 渲染）
- 说明：TextClock 自走 + TICK 分钟闹钟兜底 + 渲染时 SimpleDateFormat 三轨并存，属于有意的双保险设计（v5.4 迁移 TextClock、v2.8 加 TICK 兜底，见 assets/README.md 版本记录）；但 `setTextViewText` 会覆盖 TextClock 的格式自走行为，闹钟成为事实上的必需品。Android 12+ 拒绝精确闹钟时降级 `setWindow()`，Doze 下分钟级走时可能滞后，TextClock 可部分缓解。
- 建议：明确以 TextClock 为主轨，TICK 仅在渲染覆盖文本 / 轮播 fallback 时生效，降低耗电与滞后概率。

**4. Receiver 全部 `exported="true"` 且接受自定义 action**
- 位置：`AndroidManifest.xml:15-18`（`NEXT` / `TICK` / `CYCLE` / `FORMAT`）
- 影响：任何第三方应用可广播触发换表情 / 刷新。现代指导是 widget receiver 使用 `exported="false"`。风险低（最多被恶搞翻表情）但不规范。

**5. SheetDragger 三个缺口**
- 位置：`smali/com/menhera/widget/SheetDragger.smali:54-98`
  - 面板高度不持久化，每次打开重置 45%，"高度可调"体验闭环缺失；
  - 首次触摸若 `getHeight()==0`，fallback 硬编码 900px（L75），非标屏上 minH=600px 会错；
  - 无速度追踪（VelocityTracker）、无松手吸附 / 回弹动画，快速甩动结束时位置生硬。

**6. 全局配置与 per-widget 配置语义混乱**
- 位置：`WidgetPrefs.smali:290-319`
- 说明：24h 制、轮播开关 / 间隔、随机点击是全局存储，但 UI 摆在单 widget 的配置页里——在 A widget 上关轮播，B widget 也跟着变，无任何提示。

**7. 多语言缺失**
- `res/values/` 仅默认中文；smali 内硬编码中文 `"收起"/"展开"`（MenheraConfigActivity.smali:342,353）、`"无法读取"`（MenheraReadmeActivity.smali:111），无法被翻译。与"广泛适配"的定位不符。

**8. 无障碍缺失**
- `res/layout/activity_config.xml` 全部控件零 `contentDescription` / `labelFor`；表情 GridView 对 TalkBack 是无名图片；拖拽手柄（纯 View + OnTouchListener）TalkBack 完全不可操作。widget 布局中仅 `widget_image` / `btn_edit` 设置了 contentDescription。

### 🟢 轻微

**9.** `updatePeriodMillis=1800000` 与自建闹钟冗余（无害，多一次 30 分钟调度）。
**10.** `appWidgetId==0` 直接静默 `finish()`（MenheraConfigActivity.smali:381）——ID 0 理论合法，极端场景下用户看到"点了没反应"。
**11.** `toggleDrawer` 用 `getChildAt(0/1)` 按位置索引取控件（MenheraConfigActivity.smali:303-358），布局结构调整即碎。
**12.** `index.html`（26KB）与 `assets/readme.html`（98KB）内容双份手工维护，容易漂移。
**13.** 时间字号公式 `min(宽×24%, 高×30%)`，钳制 [15,64]（MenheraBaseWidgetProvider.smali:657-694）——2×1 超小尺寸时日期行与表情可能挤压，属打磨项。

## 三、功能完成度统计

| 功能 | 状态 |
|---|---|
| 31 张表情选择 / 网格 / 空态占位 | ✅ 完成 |
| 时间版 / 纯图版双 Provider | ✅ 完成 |
| 12/24 小时制切换（配置页 + 点按切换） | ✅ 完成（FORMAT action 有发送方，非死代码） |
| 轮播（间隔 1-1440 分钟钳制）+ 点击切换（顺序 / 随机） | ✅ 完成 |
| 白 / 黑字色、编辑按钮显隐 | ✅ 完成 |
| 底部弹层 + 拖拽 30%~全屏（含 clamp） | ⚠️ 完成但高度不记忆、无松手动画 |
| 开机 / 换包恢复闹钟（MenheraBootReceiver） | ✅ 完成 |
| 精确闹钟权限检查 + 降级（a.smali / b.smali 桥接） | ✅ 完成 |
| 配置返回路径（保存 RESULT_OK / 取消 RESULT_CANCELED / 点空白关闭） | ✅ 完成 |
| 选择器预览 / 删除清理 / 恢复迁移 / 多语言 / 无障碍 | ❌ 未实现 |

**半成品 / 未闭环共 5 处，未发现死代码。**

## 四、优先级修复建议

1. **P0**：修 `flag()` 补 `FLAG_IMMUTABLE`（2b 条），这是功能性 bug。
2. **P0**：补 `previewImage`（31 张表情合成图即可）+ v28 `previewLayout` —— 成本最低、观感收益最大。
3. **P0**：补 `onDeleted` 清理 per-widget prefs；实现 `onRestored` 做 ID 迁移；或将 `allowBackup` 关闭避免半吊子恢复。
4. **P1**：面板高度持久化到 WidgetPrefs（UP 时写回、onCreate 读回）；SheetDragger 增加 VelocityTracker + 松手动画。
5. **P1**：widget receiver `exported` 改 `false`；走时明确以 TextClock 为主轨。
6. **P2**：全局项（24h / 轮播 / 随机）从 per-widget 配置页拆出，或加"应用到全部"提示；activity_config 补 contentDescription / labelFor。

## 五、后续迭代方向

- **根治可维护性**：smali 工程只适合打补丁，建议按现行为反推 Java 源码工程重建（类名 / 行为已完全摸清，工作量约一天），从干净源码建立 git 仓库。assets/README.md 中已记录原工程的完整 Java 结构（`app/src/main/java/com/menhera/widget/` 下 7 个类 + Gradle + R8），可作为重建蓝本。
- **新功能候选**：日期行显隐开关；字色扩展为色板；表情分组；点击行为扩展（打开配置 / 换表情 / 自定义）。
- **工程卫生**：index.html 与 assets/readme.html 单一来源化（构建脚本二选一生成）。

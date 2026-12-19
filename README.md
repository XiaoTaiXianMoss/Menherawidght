# 桌上胡桃 · MenheraWidget

> 七濑胡桃（Menhera-chan）主题 Android 桌面小组件与入口页。**Kotlin + Jetpack Compose 实现**，非官方粉丝作品，MIT 开源。

一枚透明的小组件：时间与日期由系统驱动，31 张表情随手可换；点开 App 还有一个四页的桌面控制台。

| 项 | 值 |
|---|---|
| 应用名 | 桌上胡桃 |
| 包名 | `com.menhera.widget` |
| 版本 | 4.0（versionCode 40） |
| 语言 / UI | Kotlin 2.0.20 · Jetpack Compose（Material 3）· 小组件传统 XML + RemoteViews |
| 存储 | Jetpack DataStore Preferences 1.1.1 |
| 字体 | 官方 MiSans（随包附带，含授权说明） |
| 构建链 | AGP 8.5.2 · Gradle 8.7 · compileSdk/targetSdk 34 · minSdk 21 |
| 表情资源 | 31 张 webp（580×580，drawable-nodpi）+ 本机自定义表情上传 |

## 功能

### 三类桌面小组件
- **胡桃时间版**：TextClock 精准走时 + 日期行，点时间切换 12/24 小时制。
- **胡桃纯表情**：只有表情，透明无底板。
- **横置小胡桃（4×2）**：时间 + 表情横排，适合平板与横屏。

### 小组件配置抽屉
- 首次添加自动弹出配置，半透明浮层浮在桌面上；按住顶部横条可上下拖动改变高度。
- 分区卡片：选择表情 / 背景色 / 时间与文字 / 表情切换 / 通用。
- 31 张内置表情 + 自定义上传图片；白字黑字、12/24 小时制、点击行为、自动轮播与间隔。
- 尺寸自适应字号；齿轮编辑按钮（默认隐藏，可在配置页开启）。

### 入口页（四页控制台）
| 页 | 内容 |
|---|---|
| 主页 | 内嵌 HTML 页面，跟随深浅色 / 横竖屏适配 |
| 配置 | 已放置小组件一览与再次编辑入口 |
| 设置 | 深浅色主题、液态玻璃导航栏调节、自定义表情管理 |
| 关于 | 素材来源、授权与版权说明 |

- **液态玻璃导航栏**：类小米汽车 App 的悬浮胶囊，底部横栏 / 平板横屏左侧竖栏自动切换。
- 可调长度、宽度、高度、内胶囊大小、透明度、文字显隐、随屏缩放，滑块与 ±1 实时预览。
- 跟随系统深浅色，或手动指定浅色 / 深色。

## 下载

前往 [Releases](https://github.com/XiaoTaiXianMoss/Menherawidght/releases) 下载最新安装包。

## 构建

需要 JDK 17+ 与 Android SDK 34+。

```bash
# 本机放好 local.properties: sdk.dir=/path/to/android-sdk
./gradlew :app:assembleRelease
```

仓库源默认将阿里云镜像置于最前、官方源兜底，国内环境下载更快；海外环境可自行调换。

**发布签名**：密钥库不随公开仓库分发。如需产出与官方发布同签名的包，请在 `~/.gradle/gradle.properties` 提供：

```
MENHERA_STORE_FILE=/path/to/menhera.jks
MENHERA_STORE_PASSWORD=***
MENHERA_KEY_ALIAS=MENHERA
MENHERA_KEY_PASSWORD=***
```

未提供时使用 debug 签名，仍可直接构建安装。发布版签名证书 SHA-256：`3452d63b…8f1168`。

## 版权与许可

- 本项目源代码以 **MIT License** 开源。
- 「七濑胡桃（七瀬くるみ / Menhera-chan）」角色及表情著作权归原权利方所有；本项目为爱好者非官方制作，与官方主体无关联。表情素材来自七濑胡桃粉丝社区，仅供学习交流，禁止商业用途。
- MiSans 字体的使用遵循其官方授权条款。
- 若内容涉及侵权，请通过 Issues 联系，我们将及时处理。

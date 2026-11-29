# 七濑胡桃小组件 · Menherawidght

一枚透明的小组件：时间与日期由系统驱动，31 张表情随手可换。非官方粉丝作品。

> 本仓库为 **apktool 反编译工程（smali 源码）**，对应 APK 版本 **v3.0 (versionCode 23)**。

## 功能

- 🕒 走时精准：时间由系统 TextClock 驱动，每分钟自动更新，不驻留后台
- 📅 日期随行：时间下方一行小字日期，字号随小组件同步缩放
- 😀 31 张表情：添加时任选，白字黑字皆带阴影，任何壁纸都清晰
- ↔️ 尺寸自由：2×1 到 4×5 自由拉伸，字号实时自适应
- 🗂️ 配置弹层：编辑页自底部滑出，高度随手可调（30% ~ 全屏拖拽）
- 🌗 12 / 24 小时制：在配置页开启，或点按桌面时间即时切换
- 🆕 广泛适配：兼容 Android 5.0+ 与 HarmonyOS 4.2 等定制桌面

## 目录结构

```
├── index.html                 # 项目主页（GitHub Pages 可直接托管）
├── AndroidManifest.xml        # 应用清单
├── apktool.yml                # apktool 工程描述（版本号等）
├── smali/                     # Dalvik 字节码源码（apktool 反编译产物）
│   └── com/menhera/widget/
│       ├── MenheraBaseWidgetProvider.smali   # 小组件核心 Provider
│       ├── MenheraConfigActivity*.smali      # 底部弹层配置页
│       ├── SheetDragger.smali                # 面板高度拖拽手势
│       ├── ExpandGridView.smali              # 完整展开的表情网格
│       └── WidgetPrefs.smali                 # 配置存取
├── res/
│   ├── layout/                # 布局（activity_config.xml 等）
│   ├── drawable/              # 矢量背景与形状
│   ├── drawable-nodpi/        # 31 张表情图（webp 580×580）
│   └── values/                # 文案、样式、资源 ID 映射
└── assets/                    # 应用内置说明页（readme.html）
```

## 构建

```bash
# 1. 回编译
java -jar apktool.jar b <本目录> -o MenheraWidget.apk

# 2. 对齐
zipalign -p -f 4 MenheraWidget.apk MenheraWidget_aligned.apk

# 3. 签名（自备 keystore）
uber-apk-signer --apks MenheraWidget_aligned.apk --ks your.jks --ksAlias YOUR_ALIAS
```

## 声明

非官方粉丝作品，仅供个人使用。七濑胡桃（Menhera-chan）形象版权归其原作者所有。

# COS17 Manager

一个使用 **ColorOS 17 设计语言** 构建的 Root 管理器界面（Jetpack Compose + Material 3）。

## 功能版块

- **头部卡片**：应用标识与超级用户总开关（渐变卡片 + Switch）
- **内核状态**：展示内核挂载状态与状态徽标
- **超级用户**：已授权应用列表（应用名 / 包名 / 授权状态）
- **模块**：模块列表（名称 / 版本 / 启用状态）
- **设置**：关于、主题、常用设置入口

## 设计规范（ColorOS 17 风格）

| 要素 | 取值 |
| --- | --- |
| 品牌主色 | `#0080FF` |
| 成功 / 警告 / 错误 | `#00BD13` / `#FF8A00` / `#E64545` |
| 浅色背景 / 卡片 | `#F0F1F2` / `#FFFFFF` |
| 深色背景 / 卡片 | `#101010` / `#1E1E1E` |
| 卡片圆角 | 20dp（头部卡片 24dp） |
| 分割线 | 0.5dp，内缩 18dp |

同时跟随系统深浅色自动切换，提供 `LightColors` / `DarkColors` 两套 Material 3 配色与 `Cos17Palette` 自定义调色板。

## 项目结构

```
├── .github/workflows/build-manager.yml   # CI：release / debug 双产物
├── gradle/libs.versions.toml             # 依赖版本目录
├── app/src/main/
│   ├── AndroidManifest.xml
│   ├── java/com/cos17/manager/
│   │   ├── MainActivity.kt               # 入口，edge-to-edge
│   │   ├── data/Models.kt                # SuperUserApp / ModuleInfo
│   │   └── ui/
│   │       ├── COS17ManagerApp.kt        # 主题与调色板
│   │       └── HomeScreen.kt             # 主界面
│   └── res/                              # 图标、颜色、主题
└── build.gradle.kts / settings.gradle.kts
```

## 构建

```bash
./gradlew assembleDebug     # Debug APK
./gradlew assembleRelease   # Release APK
```

- `applicationId`：`com.cos17.manager`（固定，不依赖任何随机化机制）
- `minSdk 26` / `compileSdk 35` / `targetSdk 35` / JDK 17
- Release 使用标准 Gradle 流程签名，无自定义 keystore 注入

推送到 `main` 分支后，GitHub Actions 会自动构建并上传 `cos17-manager-release` 与 `cos17-manager-debug` 两个 Artifact。

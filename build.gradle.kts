// 根项目构建脚本:声明插件版本,不在此模块应用
plugins {
    id("com.android.application") version "8.5.2" apply false
    id("org.jetbrains.kotlin.android") version "2.0.20" apply false
    // Kotlin 2.0 起,Compose 编译器由独立插件提供,版本号与 Kotlin 保持一致
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.20" apply false
}

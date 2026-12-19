// App 模块构建脚本
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.menhera.widget"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.menhera.widget"
        minSdk = 21
        targetSdk = 34
        versionCode = 40
        versionName = "4.0"
    }

    // 正式签名配置:密钥库不随公开仓库分发,通过环境变量/本地 gradle.properties 提供。
    // -local.properties 或 ~/.gradle/gradle.properties 中可写:
    //   MENHERA_STORE_FILE=/path/to/menhera.jks
    //   MENHERA_STORE_PASSWORD=xxx
    //   MENHERA_KEY_ALIAS=MENHERA
    //   MENHERA_KEY_PASSWORD=xxx
    // -未提供时 release 回退为 debug 签名,保证 clone 后仍可直接构建。
    val releaseStoreFile = providers.gradleProperty("MENHERA_STORE_FILE").orNull
    signingConfigs {
        if (releaseStoreFile != null) {
            create("release") {
                storeFile = file(releaseStoreFile)
                storePassword = providers.gradleProperty("MENHERA_STORE_PASSWORD").orNull.orEmpty()
                keyAlias = providers.gradleProperty("MENHERA_KEY_ALIAS").orNull.orEmpty()
                keyPassword = providers.gradleProperty("MENHERA_KEY_PASSWORD").orNull.orEmpty()
            }
        }
    }

    buildTypes {
        release {
            if (releaseStoreFile != null) {
                signingConfig = signingConfigs.getByName("release")
            }
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        compose = true
    }
}

dependencies {
    // ---- Kotlin / 协程 ----
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")

    // ---- AndroidX 基础 ----
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.6")

    // ---- Compose(配置页 UI) ----
    implementation("androidx.activity:activity-compose:1.9.2")
    implementation(platform("androidx.compose:compose-bom:2024.09.03"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material3:material3-window-size-class")   // WindowSizeClass 响应式
    debugImplementation("androidx.compose.ui:ui-tooling")

    // ---- DataStore Preferences(配置存储) ----
    implementation("androidx.datastore:datastore-preferences:1.1.1")

    // 桌面小组件走系统框架 android.appwidget,无需额外依赖
}

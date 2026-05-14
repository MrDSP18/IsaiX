plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidLibrary)
}

kotlin {
    androidTarget()
    jvm("desktop")

    sourceSets {
        commonMain.dependencies {
            implementation(libs.coroutines.core)
            api(project(":core:model"))
        }
        androidMain.dependencies {
            implementation(libs.media3.exoplayer)
            implementation(libs.media3.session)
        }
    }
}

android {
    namespace = "com.isaix.core.audio"
    compileSdk = 34
    defaultConfig {
        minSdk = 24
    }
}

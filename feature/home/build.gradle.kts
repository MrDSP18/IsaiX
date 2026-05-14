plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.composeMultiplatform)
}

kotlin {
    androidTarget()
    jvm("desktop")

    sourceSets {
        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.ui)
            implementation(project(":core:designsystem"))
            implementation(project(":core:model"))
            implementation(libs.koin.compose)
        }
    }
}

android {
    namespace = "com.isaix.feature.home"
    compileSdk = 34
    defaultConfig {
        minSdk = 24
    }
}

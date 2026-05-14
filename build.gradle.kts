buildscript {
    dependencies {
        classpath(libs.plugins.androidApplication)
        classpath(libs.plugins.androidLibrary)
        classpath(libs.plugins.kotlinAndroid)
        classpath(libs.plugins.kotlinMultiplatform)
        classpath(libs.plugins.composeCompiler)
    }
}

plugins {
    alias(libs.plugins.androidApplication) apply false
    alias(libs.plugins.androidLibrary) apply false
    alias(libs.plugins.kotlinAndroid) apply false
    alias(libs.plugins.kotlinMultiplatform) apply false
    alias(libs.plugins.composeCompiler) apply false
    alias(libs.plugins.composeMultiplatform) apply false
}

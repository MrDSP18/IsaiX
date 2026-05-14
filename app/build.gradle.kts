android {
    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            
            // Baseline Profiles for startup performance
            signingConfig = signingConfigs.getByName("debug") // Placeholder
        }
    }
    
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
            excludes += "DebugProbesKt.bin"
        }
    }
}

dependencies {
    // Performance: Baseline Profiles
    implementation("androidx.profileinstaller:profileinstaller:1.3.1")
}

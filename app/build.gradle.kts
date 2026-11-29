plugins {
    id("com.android.application")
}

android {
    namespace = "eu.rekawek.coffeegb.android"
    compileSdk = 36

    buildFeatures {
        buildConfig = true
    }

    defaultConfig {
        applicationId = "com.pocketboy.gb"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0-pocketboy"
        buildConfigField("boolean", "DIAGNOSTICS_ENABLED", "false")
    }

    buildTypes {
        debug {
            isMinifyEnabled = false
            isShrinkResources = false
        }
        release {
            // Signed with the auto-generated debug key so the APK can be sideloaded directly.
            // debuggable remains false, and R8 strips the disabled diagnostics paths.
            signingConfig = signingConfigs.getByName("debug")
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
        isCoreLibraryDesugaringEnabled = true
    }

    lint {
        abortOnError = false
        checkReleaseBuilds = false
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.1.5")

    // Coffee GB MIT-licensed emulation core + portable UI/menu model.
    implementation("eu.rekawek.coffeegb:controller:2.1.10")
    implementation("eu.rekawek.coffeegb:ui-portable:2.1.10")

    // Optional device integrations used by the upstream Android frontend.
    implementation("androidx.camera:camera-camera2:1.6.1")
    implementation("androidx.camera:camera-core:1.6.1")
    implementation("androidx.camera:camera-lifecycle:1.6.1")
    implementation("androidx.lifecycle:lifecycle-process:2.11.0")
}

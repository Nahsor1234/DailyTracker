plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.nahsor1234.dailytracker"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.nahsor1234.dailytracker"
        minSdk = 26
        targetSdk = 35 // Revisit against current Google Play requirements at release
        versionCode = 7
        versionName = "1.6"

        buildConfigField("String", "SUPABASE_URL", "\"https://tbrnzealznagqednxdem.supabase.co\"")
        buildConfigField("String", "SUPABASE_PUBLISHABLE_KEY", "\"sb_publishable_o1N52cNJa6Vb6Hts6tOX_Q_JHdOghbK\"")
    }

    buildTypes {
        release {
            // R8 optimisation and shrinking: the Compose performance guide recommends judging
            // smoothness on a release build, and the debug build is noticeably slower.
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            // Signed with the same key as the debug build, so the release APK installs over the
            // existing app without uninstalling it (CI loads the permanent key into this keystore).
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)

    debugImplementation(libs.androidx.compose.ui.tooling)

    testImplementation(libs.junit)
}

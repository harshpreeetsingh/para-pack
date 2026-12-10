plugins {
    id("com.android.application")
}

android {
    namespace = "dev.appstract.iconpack"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.harsh.personaliosiconpack"
        minSdk = 21
        targetSdk = 36
        versionCode = 56
        versionName = "5.0.53"
        // Keep app/src/main/res/xml/themeinfo.xml in sync (Atom Launcher metadata).
        multiDexEnabled = true
    }

    // Keep the APK signing block independent of dependency metadata.
    dependenciesInfo {
        includeInApk = false
        includeInBundle = false
    }

    buildTypes {
        release {
            isDebuggable = false
            isMinifyEnabled = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    bundle {
        language {
            enableSplit = false
        }
    }
}

dependencies {
    implementation("com.github.Donnnno:candybar-foss:3.23.0")
}

val copyXMLs = tasks.register<Copy>("copyXMLs") {
    from("$projectDir/src/main/res/xml") {
        include("appfilter.xml", "drawable.xml")
    }
    into("$projectDir/src/main/assets/")
}

tasks.configureEach {
    if (name == "preBuild") {
        dependsOn(copyXMLs)
    }
}

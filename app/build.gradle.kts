import javax.xml.parsers.DocumentBuilderFactory
import org.w3c.dom.Element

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
        versionCode = 61
        versionName = "5.0.58"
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

val verifyIconCatalog = tasks.register("verifyIconCatalog") {
    val filter = layout.projectDirectory.file("src/main/res/xml/appfilter.xml")
    val gallery = layout.projectDirectory.file("src/main/res/xml/drawable.xml")
    inputs.files(filter, gallery)

    doLast {
        val parser = DocumentBuilderFactory.newInstance().newDocumentBuilder()
        val galleryItems = parser.parse(gallery.asFile).getElementsByTagName("item")
        val icons = (0 until galleryItems.length)
            .map { (galleryItems.item(it) as Element).getAttribute("drawable") }
            .toSet()
        val filterItems = parser.parse(filter.asFile).documentElement.childNodes
        val components = mutableSetOf<String>()
        for (index in 0 until filterItems.length) {
            val entry = filterItems.item(index) as? Element ?: continue
            if (entry.tagName == "version") continue
            check(entry.tagName == "item") {
                "Para Pack only supports explicit icon mappings: ${entry.tagName}"
            }
            val component = entry.getAttribute("component")
            val drawable = entry.getAttribute("drawable")
            check(component.matches(Regex("""ComponentInfo\{[\w.]+/[\w.$]+}"""))) {
                "Expected an exact Android launcher component: $component"
            }
            check(components.add(component)) { "Duplicate launcher component: $component" }
            check(drawable in icons) { "$component references an icon outside the gallery: $drawable" }
        }
    }
}

tasks.named("preBuild") {
    dependsOn(verifyIconCatalog)
}

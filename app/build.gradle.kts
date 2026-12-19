import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt)
}

// Signing material is user-controlled and never committed (see .gitignore).
val keystoreProps = Properties().apply {
    val f = rootProject.file("keystore.properties")
    if (f.exists()) f.inputStream().use { load(it) }
}

android {
    namespace = "com.wakequest.alarm"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.wakequest.alarm"
        minSdk = 26
        targetSdk = 35 // Bump to latest stable when verifying the toolchain.
        versionCode = 1
        versionName = "0.1.0-phase1"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    signingConfigs {
        if (keystoreProps.containsKey("storeFile")) {
            create("release") {
                storeFile = rootProject.file(keystoreProps.getProperty("storeFile"))
                storePassword = keystoreProps.getProperty("storePassword")
                keyAlias = keystoreProps.getProperty("keyAlias")
                keyPassword = keystoreProps.getProperty("keyPassword")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            isDebuggable = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            // No debug signing fallback: unsigned output if no keystore.properties exists.
            signingConfigs.findByName("release")?.let { signingConfig = it }
        }
        debug {
            applicationIdSuffix = ".debug"
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
    buildFeatures { compose = true }
    packaging { resources.excludes += "/META-INF/{AL2.0,LGPL2.1}" }
    testOptions {
        unitTests.isReturnDefaultValues = true
        unitTests.isIncludeAndroidResources = true
    }
    lint {
        abortOnError = true
        warningsAsErrors = false
        checkReleaseBuilds = true
        xmlReport = true
        htmlReport = true
    }
}

ksp { arg("room.schemaLocation", "$projectDir/schemas") }

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.navigation.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.icons.extended)
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    ksp(libs.androidx.room.compiler)
    implementation(libs.androidx.datastore.preferences)
    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)
    implementation(libs.hilt.navigation.compose)
    implementation(libs.kotlinx.coroutines.android)
    debugImplementation(libs.androidx.compose.ui.tooling)

    testImplementation(libs.junit)
    testImplementation(libs.kotlinx.coroutines.test)
}

// Privacy gate: fails the build if the merged release manifest requests INTERNET or any forbidden permission.
val forbiddenPermissions = listOf(
    "INTERNET", "READ_CONTACTS", "WRITE_CONTACTS", "READ_SMS", "SEND_SMS", "RECEIVE_SMS",
    "READ_CALL_LOG", "WRITE_CALL_LOG", "READ_PHONE_STATE", "ACCESS_FINE_LOCATION",
    "ACCESS_COARSE_LOCATION", "MANAGE_EXTERNAL_STORAGE", "QUERY_ALL_PACKAGES",
    "REQUEST_INSTALL_PACKAGES", "SYSTEM_ALERT_WINDOW", "BIND_ACCESSIBILITY_SERVICE",
    "BIND_DEVICE_ADMIN", "BIND_NOTIFICATION_LISTENER_SERVICE"
)
tasks.register("verifyReleaseManifest") {
    group = "verification"
    description = "Fails if the merged release manifest declares INTERNET or other forbidden permissions."
    dependsOn("processReleaseMainManifest")
    doLast {
        val intermediates = layout.buildDirectory.get().asFile.resolve("intermediates")
        val manifests = fileTree(intermediates) {
            include("**/merged_manifest*/release*/**/AndroidManifest.xml")
        }.files
        check(manifests.isNotEmpty()) { "No merged release manifest found under $intermediates; cannot verify." }
        manifests.forEach { m ->
            val text = m.readText()
            val hits = forbiddenPermissions.filter { text.contains("android.permission.$it\"") }
            check(hits.isEmpty()) { "Forbidden permissions in ${m.path}: $hits" }
        }
        println("verifyReleaseManifest: OK (${manifests.size} manifest(s) checked)")
    }
}

// The privacy gate is part of `check`, so `./gradlew check` and CI enforce it.
tasks.named("check") { dependsOn("verifyReleaseManifest") }

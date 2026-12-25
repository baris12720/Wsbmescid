plugins {
id("com.android.application") version "8.3.2"
id("org.jetbrains.kotlin.android") version "1.9.22"
}

android {
namespace = "org.wsb.mescidtv"
compileSdk = 34

defaultConfig {
    applicationId = "org.wsb.mescidtv"
    minSdk = 21
    targetSdk = 34

    versionCode = (project.findProperty("appVersionCode") as String?)
        ?.toIntOrNull() ?: 1

    versionName = "1.0.0"

    testInstrumentationRunner =
        "androidx.test.runner.AndroidJUnitRunner"
}

signingConfigs {
    create("mescid") {
        storeFile = file("mescid-release.keystore")
        storePassword = System.getenv("MESClD_STORE_PASSWORD") ?: ""
        keyAlias = "mescid"
        keyPassword = System.getenv("MESClD_KEY_PASSWORD") ?: ""
    }
}

lint {
    checkReleaseBuilds = false
    abortOnError = false
}

buildTypes {
    release {
        signingConfig = signingConfigs.getByName("mescid")
        isMinifyEnabled = false

        proguardFiles(
            getDefaultProguardFile("proguard-android-optimize.txt"),
            "proguard-rules.pro"
        )
    }

    debug {
        isDebuggable = true
        signingConfig = signingConfigs.getByName("mescid")
    }
}

compileOptions {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
}

kotlinOptions {
    jvmTarget = "1.8"
}

buildFeatures {
    viewBinding = true
}

}

dependencies {
implementation("androidx.core:core-ktx:1.12.0")
implementation("androidx.appcompat:appcompat:1.6.1")
implementation("androidx.leanback:leanback:1.0.0")
implementation("androidx.webkit:webkit:1.10.0")
implementation("com.google.android.material:material:1.11.0")

testImplementation("junit:junit:4.13.2")
androidTestImplementation("androidx.test.ext:junit:1.1.5")
androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")

}

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "so.kontext.video.example"
    compileSdk = 35

    defaultConfig {
        applicationId = "so.kontext.video.example"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
        // `example-dev` is this example's own token: it gets test ads only. To run with your publisher token:
        // `-PkontextPublisherToken=…`, or `kontextPublisherToken=…` in ~/.gradle/gradle.properties.
        val publisherToken = providers.gradleProperty("kontextPublisherToken").getOrElse("example-dev")
        buildConfigField("String", "PUBLISHER_TOKEN", "\"$publisherToken\"")
    }

    buildFeatures {
        buildConfig = true
    }
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    // The SDK with its Media3 adapter: ads.track(exoPlayer).
    implementation(project(":video-media3"))
    implementation(libs.androidx.activity)
    implementation(libs.androidx.media3.exoplayer)
    implementation(libs.androidx.media3.ui)
}

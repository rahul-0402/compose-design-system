plugins {
    alias(libs.plugins.convention.android.application)
    alias(libs.plugins.convention.android.compose)
}

android {
    namespace = "dev.rahulghag.catalog"

    defaultConfig {
        applicationId = "dev.rahulghag.catalog"
        versionCode = 1
        versionName = "0.1"
    }
}

dependencies {
    implementation(projects.designsystem)
    implementation(libs.androidx.activity.compose)
    implementation(libs.kotlinx.coroutines.core)
}

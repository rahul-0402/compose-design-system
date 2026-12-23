plugins {
    alias(libs.plugins.convention.android.library)
    alias(libs.plugins.convention.android.compose)
    alias(libs.plugins.convention.android.screenshot)
    alias(libs.plugins.convention.android.abi)
    alias(libs.plugins.convention.publishing)
}

android {
    namespace = "dev.rahulghag.designsystem"
}

dependencies {
    api(libs.androidx.compose.ui)
    api(libs.androidx.compose.material3)
    implementation(libs.kotlinx.coroutines.core)
}

composeCompiler {
    stabilityConfigurationFiles.add(layout.projectDirectory.file("compose-stability.conf"))
}

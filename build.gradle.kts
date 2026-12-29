plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.compose.compiler) apply false
    alias(libs.plugins.spotless) apply false
    alias(libs.plugins.dependency.analysis) apply false
    alias(libs.plugins.kover) apply false
    alias(libs.plugins.roborazzi) apply false
    alias(libs.plugins.maven.publish) apply false
    alias(libs.plugins.convention.spotless)
    alias(libs.plugins.convention.dependency.analysis)
    alias(libs.plugins.convention.coverage)
}

dependencies {
    kover(projects.designsystem)
    kover(projects.catalog)
}

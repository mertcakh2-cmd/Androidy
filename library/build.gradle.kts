plugins {
id("com.android.library")
id("org.jetbrains.kotlin.android")
id("maven-publish")
}

android {
namespace = "androidy.make.decoration3"
compileSdk = 35

defaultConfig {
    minSdk = 24
}

buildFeatures {
    compose = true
}

}

dependencies {
val composeBom = platform("androidx.compose:compose-bom:2025.02.00")

implementation(composeBom)
implementation 'com.github.mertcakh2-cmd:TLOOK:Tag'
implementation("androidx.compose.ui:ui")
implementation("androidx.compose.ui:ui-graphics")
implementation("androidx.compose.ui:ui-tooling-preview")
implementation("androidx.compose.material3:material3")
implementation("androidx.compose.runtime:runtime")

debugImplementation("androidx.compose.ui:ui-tooling")

}

afterEvaluate {
publishing {
publications {
register<MavenPublication>("release") {
from(components["release"])

            groupId = "com.github.mertcakh2-cmd"
            artifactId = "Android"
            version = "1.0.0"
        }
    }
}

}

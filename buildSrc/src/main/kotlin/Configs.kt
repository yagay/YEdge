import org.gradle.api.JavaVersion

object Configs {
    const val compileSdk = 36
    const val minSdk = 35
    const val targetSdk = 36

    const val namespace = "com.fan.edgex"
    const val applicationId = "com.fan.edgex"
    const val versionCode = 211
    const val versionName = "2.1.1"

    val javaVersion = JavaVersion.VERSION_17
    const val jvmTarget = "17"
}

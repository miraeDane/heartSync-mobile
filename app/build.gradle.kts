plugins {
    alias(libs.plugins.androidApplication)
}

android {
    namespace = "com.example.heartsync_mobile"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.heartsync_mobile"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation(files("C:\\Users\\MARY MAE RIZALDO\\AndroidStudioProjects\\HeartSync_Mobile\\app\\libs\\jtds-1.3.1.jar"))
    implementation(fileTree(mapOf(
        "dir" to "C:\\Users\\MARY MAE RIZALDO\\Dropbox\\PC\\Downloads\\MySqlJdbcDriver",
        "include" to listOf("*.aar", "*.jar"),
//        "exclude" to listOf()
    )))
    implementation(fileTree(mapOf(
        "dir" to "C:\\Users\\MARY MAE RIZALDO\\Dropbox\\PC\\Downloads\\MySqlJdbcDriver",
        "include" to listOf("*.aar", "*.jar"),
//        "exclude" to listOf()
    )))

    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

}
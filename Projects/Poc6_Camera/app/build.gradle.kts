plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)

    // firebase
    id("com.google.gms.google-services")
}

android {
    namespace = "com.example.poc6_camera"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.poc6_camera"
        minSdk = 24
        targetSdk = 35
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
        sourceCompatibility = JavaVersion.VERSION_17 //version upgraded
        targetCompatibility = JavaVersion.VERSION_17 //version upgraded
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.camera.view)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    //Version upgraded
    implementation("org.jetbrains.kotlin:kotlin-stdlib:2.1.0")

    //fire base
    implementation(platform("com.google.firebase:firebase-bom:33.9.0"))
    implementation("com.google.firebase:firebase-analytics")

    //firebase push notification
    implementation("com.google.firebase:firebase-messaging-ktx:23.2.1")

    //camera
    implementation ("androidx.camera:camera-core:1.3.0")
    implementation ("androidx.camera:camera-camera2:1.3.0")
    implementation ("androidx.camera:camera-lifecycle:1.3.0")
    implementation ("androidx.camera:camera-view:1.3.0")
//    splash screen
    implementation ("androidx.core:core-splashscreen:1.0.1")

}
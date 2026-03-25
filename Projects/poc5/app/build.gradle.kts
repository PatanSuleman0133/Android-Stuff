plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    // firebase
    id("com.google.gms.google-services")
    // firebase crashlytics
    id("com.google.firebase.crashlytics")
}

android {
    namespace = "com.example.poc5"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.poc5"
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
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    //fire base
    implementation(platform("com.google.firebase:firebase-bom:33.9.0"))
    implementation("com.google.firebase:firebase-analytics")
    //firebase auth
    implementation("com.google.firebase:firebase-auth-ktx")
    //fire base crashlystics
    implementation("com.google.firebase:firebase-crashlytics-ktx")
    implementation("com.google.firebase:firebase-analytics-ktx") // Optional but recommended

    //fire base realtime database
    implementation ("com.google.firebase:firebase-database")
    implementation ("androidx.work:work-runtime:2.7.1")

    //work manager
    implementation ("androidx.work:work-runtime-ktx:2.8.1")
}
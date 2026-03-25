plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
//    roomdatabase
    id("kotlin-kapt")
// firebase
    id("com.google.gms.google-services")
// firebase crashlyticsd
    id("com.google.firebase.crashlytics")
}
android {
    namespace = "com.example.practice"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.practice"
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
        jvmTarget = "17" //version upgraded
    }
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.legacy.support.v4)
    implementation(libs.androidx.lifecycle.livedata.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.fragment.ktx)
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    //Version upgraded (kotlin migration)
    implementation("org.jetbrains.kotlin:kotlin-stdlib:2.1.0")

    //retrofit
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    // logging retrofit
    implementation("com.squareup.okhttp3:logging-interceptor:4.9.3")

    // Room Database
    implementation("androidx.room:room-runtime:2.6.1")
    kapt("androidx.room:room-compiler:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")

    //work manager
    implementation ("androidx.work:work-runtime-ktx:2.8.1")

    //fire base
    implementation(platform("com.google.firebase:firebase-bom:33.9.0"))
    implementation("com.google.firebase:firebase-analytics")
    //firebase auth
    implementation("com.google.firebase:firebase-auth-ktx")
    //fire base crashlystics
    implementation("com.google.firebase:firebase-crashlytics-ktx")
    implementation("com.google.firebase:firebase-analytics-ktx") // Optional but recommended
    //firebase push notification
    implementation("com.google.firebase:firebase-messaging-ktx:23.2.1")

    //camera
    implementation ("androidx.camera:camera-core:1.3.0")
    implementation ("androidx.camera:camera-camera2:1.3.0")
    implementation ("androidx.camera:camera-lifecycle:1.3.0")
    implementation ("androidx.camera:camera-view:1.3.0")

    //security with sharedPreference
    implementation ("androidx.security:security-crypto:1.1.0-alpha06")


    // Unit Testing
    testImplementation ("junit:junit:4.13.2")
    testImplementation ("org.mockito:mockito-core:5.2.0")
    testImplementation ("org.mockito.kotlin:mockito-kotlin:5.1.0")

    // Coroutines Testing
    testImplementation ("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.7.1")

    // Paging 3 Testing
    testImplementation ("androidx.paging:paging-common-ktx:3.2.1")

    // Room Testing
    testImplementation ("androidx.room:room-testing:2.6.1")

    // Android Instrumentation Testing
    androidTestImplementation ("androidx.test.ext:junit:1.1.5")
    androidTestImplementation ("androidx.test.espresso:espresso-core:3.5.1")

    // Jetpack Compose UI Testing
    androidTestImplementation ("androidx.compose.ui:ui-test-junit4:1.6.0")

    // Debugging UI tests
    debugImplementation ("androidx.compose.ui:ui-test-manifest:1.6.0")
}
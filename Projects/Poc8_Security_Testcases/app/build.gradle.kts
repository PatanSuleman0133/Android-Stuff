plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    //test coverage
    id("jacoco")
}

android {
    namespace = "com.example.poc8_security_testcases"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.poc8_security_testcases"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        //for test coverage
        debug {
            isTestCoverageEnabled = true // Enable test coverage for Debug
        }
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
    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.ui.android)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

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

    // for Navigation testing in UI
    androidTestImplementation ("androidx.test.espresso:espresso-intents:3.5.1")


    //for test coverage
    androidTestImplementation("org.jacoco:org.jacoco.core:0.8.8")


}

//for test coverage
tasks.register<JacocoReport>("jacocoTestReport") {
    dependsOn("testDebugUnitTest")

    reports {
        html.required.set(true)
        xml.required.set(true)
        csv.required.set(false)
    }

    executionData.setFrom(
        fileTree(buildDir).matching {
            include("jacoco/testDebugUnitTest.exec")
        }
    )

    sourceDirectories.setFrom(files("$projectDir/src/main/java"))
    classDirectories.setFrom(files("$buildDir/tmp/kotlin-classes/debug"))
}

// for test coverrage to convert .ce to index.htlm
tasks.register<JacocoReport>("jacocoAndroidTestReport") {
    dependsOn("connectedDebugAndroidTest")

    reports {
        html.required.set(true)
        xml.required.set(true)
        csv.required.set(false)
    }

    executionData.setFrom(fileTree("app/build/outputs/code-coverage/connected/") {
        include("**/*.ec")
    })

    sourceDirectories.setFrom(files("$projectDir/src/main/java"))
    classDirectories.setFrom(files("$buildDir/tmp/kotlin-classes/debug"))
}


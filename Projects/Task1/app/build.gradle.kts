//plugins {
//    alias(libs.plugins.android.application)
//    alias(libs.plugins.kotlin.android)
//}
//
//android {
//    namespace = "com.example.task1"
//    compileSdk = 35
//
//    defaultConfig {
//        applicationId = "com.example.task1"
//        minSdk = 24
//        targetSdk = 35
//        versionCode = 1
//        versionName = "1.0"
//
//        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
//    }
//
//    buildTypes {
//        release {
//            isMinifyEnabled = false
//            proguardFiles(
//                getDefaultProguardFile("proguard-android-optimize.txt"),
//                "proguard-rules.pro"
//            )
//        }
//    }
//    compileOptions {
//        sourceCompatibility = JavaVersion.VERSION_1_8
//        targetCompatibility = JavaVersion.VERSION_1_8
//    }
//    kotlinOptions {
//        jvmTarget = "1.8"
//    }
//}
//
//dependencies {
//
//    implementation(libs.androidx.core.ktx)
//    implementation(libs.androidx.appcompat)
//    implementation(libs.material)
//    implementation(libs.androidx.activity)
//    implementation(libs.androidx.constraintlayout)
//    testImplementation(libs.junit)
//    androidTestImplementation(libs.androidx.junit)
//    androidTestImplementation(libs.androidx.espresso.core)
//    // Unit Testing
//    testImplementation ("junit:junit:4.13.2")
//    testImplementation ("org.mockito:mockito-core:5.2.0")
//    testImplementation ("org.mockito.kotlin:mockito-kotlin:5.1.0")
//
//    // Coroutines Testing
//    testImplementation ("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.7.1")
//
//    // Paging 3 Testing
//    testImplementation ("androidx.paging:paging-common-ktx:3.2.1")
//
//    // Room Testing
//    testImplementation ("androidx.room:room-testing:2.6.1")
//
//    // Android Instrumentation Testing
//    androidTestImplementation ("androidx.test.ext:junit:1.1.5")
//    androidTestImplementation ("androidx.test.espresso:espresso-core:3.5.1")
//
//    // Jetpack Compose UI Testing
//    androidTestImplementation ("androidx.compose.ui:ui-test-junit4:1.6.0")
//
//    // Debugging UI tests
//    debugImplementation ("androidx.compose.ui:ui-test-manifest:1.6.0")
//}

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    id("jacoco") // ✅ Add Jacoco Plugin for Test Coverage
}

android {
    namespace = "com.example.task1"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.task1"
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    kotlinOptions {
        jvmTarget = "1.8"
    }
}

// ✅ Jacoco Test Coverage Task
tasks.register<JacocoReport>("jacocoTestReport") {
    dependsOn("testDebugUnitTest") // ✅ Runs unit tests before generating coverage report

    reports {
        xml.required.set(true)
        html.required.set(true)
        csv.required.set(false)
    }

    val fileFilter = listOf(
        "**/R.class", "**/R\$*.class", "**/BuildConfig.*",
        "**/Manifest*.*", "**/*Test*.*", "**/android/**/*.*"
    )

    val javaClasses = fileTree("${buildDir}/intermediates/javac/debug") {
        exclude(fileFilter)
    }

    val kotlinClasses = fileTree("${buildDir}/tmp/kotlin-classes/debug") {
        exclude(fileFilter)
    }

    val sourceDirs = listOf("src/main/java", "src/main/kotlin")

    classDirectories.setFrom(files(javaClasses, kotlinClasses))
    sourceDirectories.setFrom(files(sourceDirs))
    executionData.setFrom(
        files("${buildDir}/outputs/unit_test_code_coverage/debugUnitTest/testDebugUnitTest.exec")
    )
}

// ✅ Dependencies Section
dependencies {
    // Core AndroidX Libraries
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)

    // Unit Testing Dependencies
    testImplementation("junit:junit:4.13.2")
    testImplementation("org.mockito:mockito-core:5.2.0")
    testImplementation("org.mockito.kotlin:mockito-kotlin:5.1.0")

    // Coroutines Testing
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.7.1")

    // Paging 3 Testing
    testImplementation("androidx.paging:paging-common-ktx:3.2.1")

    // Room Database Testing
    testImplementation("androidx.room:room-testing:2.6.1")

    // Android UI Testing Dependencies
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")

    // Jetpack Compose UI Testing
    androidTestImplementation("androidx.compose.ui:ui-test-junit4:1.6.0")

    // Debugging UI Tests
    debugImplementation("androidx.compose.ui:ui-test-manifest:1.6.0")
}

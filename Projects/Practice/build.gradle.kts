// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    //firebase
    id("com.google.gms.google-services") version "4.4.2" apply false
    //fire base crashlystics
    id("com.google.firebase.crashlytics") version "2.9.9" apply false

    // Kotlin Gradle Plugin (kotlin migration)
    id("org.jetbrains.kotlin.jvm") version "2.1.0" apply false


}

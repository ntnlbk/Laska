plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.hilt)
    alias(libs.plugins.kotlin.kapt)
    id("org.jetbrains.kotlin.plugin.serialization") version "1.9.0"
    id("androidx.navigation.safeargs.kotlin")
    id("com.google.gms.google-services")
    id("kotlin-parcelize")
}

android {
    namespace = "laska.daily.bible.meditation"
    compileSdk = 36

    defaultConfig {
        applicationId = "laska.daily.bible.meditation"
        minSdk = 26
        targetSdk = 36
        versionCode = 10
        versionName = "1.4.3"
        resourceConfigurations.addAll(listOf("ru", "be"))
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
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

    // Retrofit
    implementation(libs.gson)
    implementation(libs.retrofit)
    implementation(libs.converter.gson)
    // Retrofit with scalar Converter
    implementation(libs.converter.scalars.v290)

    // Retrofit with Kotlin serialization Converter
    implementation(libs.retrofit2.kotlinx.serialization.converter)
    implementation(libs.okhttp)

    // Kotlin serialization
    implementation(libs.kotlinx.serialization.json.v151)

    //Coroutines
    implementation(libs.kotlinx.coroutines.android)

    // Hilt
    implementation(libs.hilt.android)
    kapt(libs.hilt.compiler)

    // Test
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    // ROOM
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx) // Essential for Coroutines support
    kapt(libs.androidx.room.compiler)      // Annotation processor

    //Jetpack Navigation
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)

    //Splash Screen
    implementation(libs.androidx.core.splashscreen)

    //ExoPlayer
    implementation(libs.androidx.media3.exoplayer)
    implementation(libs.androidx.media3.exoplayer.dash)
    implementation(libs.androidx.media3.ui)
    implementation(libs.androidx.media3.ui.compose)
    implementation(libs.androidx.media3.session)

    //preferences datastore
    implementation(libs.androidx.datastore.preferences)

    //firebase analytics
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.analytics)

    //google play review API
    implementation(libs.review)
    implementation(libs.review.ktx)

    //firestore
    implementation(libs.firebase.firestore)

    // ZXing for dynamic QR code bitmap generation
    implementation(libs.core)

    // Coil for image loading
    implementation(libs.coil)

    implementation(libs.gson.v2101)
}

kapt {
    correctErrorTypes = true
}
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")

    //id("kotlin-kapt")
    id("com.google.devtools.ksp")
    id("kotlin-parcelize")

    id("androidx.navigation.safeargs.kotlin")
    id("com.google.dagger.hilt.android")

    id("com.google.gms.google-services")  // Add the Google services Gradle plugin
    id("com.google.firebase.crashlytics") // Add the Crashlytics Gradle plugin// Add the Crashlytics Gradle plugin
}

android {
    signingConfigs {
        /*getByName("debug") {
            storeFile = file("C:\\Users\\User\\.android\\debug.keystore")
            storePassword = "android"
            keyAlias = "androiddebugkey"
            keyPassword = "android"
        }*/
        create("release") {
            storeFile =
                file("D:\\DOCUMENTOS\\android\\myprojects\\apk_signing\\conquistadores_pentecostales\\signing_conquistadores_app.jks")
            storePassword = "conquistadoresP"
            keyAlias = "key0"
            keyPassword = "conquistadoresP"
        }
    }
    namespace = "com.maggiver.conquistadorespentecostales"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.maggiver.conquistadorespentecostales"
        minSdk = 23
        targetSdk = 34
        versionCode = 10
        versionName = "1.0.9"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        getByName("release") {
            signingConfig = signingConfigs.getByName("release")
            isDebuggable = false
            manifestPlaceholders += mapOf()
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            manifestPlaceholders["cleartextTrafficPermitted"] = true
            resValue("string", "nameApp", "Congreso DTO26")
            buildConfigField("String", "API_CONGRESO_APP_PROD", "\"${rootProject.extra["API_URL_BASE_PROD"]}\"")
            signingConfig = signingConfigs.getByName("release")

            //android.defaultConfig.ndk.debugSymbolLevel = "FULL"
            ndk.debugSymbolLevel = "FULL"
        }

        getByName("debug") {
            applicationIdSuffix = ".Debug"
            isDebuggable = true
            manifestPlaceholders["cleartextTrafficPermitted"] = true
            resValue("string", "nameApp", "Congreso DTO26 App[DEBUG]")
            buildConfigField("String", "API_CONGRESO_APP_DEBUG", "\"${rootProject.extra["API_URL_BASE_DEV"]}\"")
        }
    }
    compileOptions {
        //isCoreLibraryDesugaringEnabled = true
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"

    }
    buildFeatures {
        viewBinding = true
        buildConfig = true
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.1"

    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    ndkVersion = "27.0.11902837 rc2"
}

dependencies {

    //core
        implementation("androidx.core:core-ktx:1.12.0")
        implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
        implementation("androidx.activity:activity-compose:1.9.0")

    //constraintLayout
        //implementation ("androidx.constraintlayout:constraintlayout-compose:1.0.1")
        implementation("androidx.constraintlayout:constraintlayout-compose:1.1.0-alpha13")

    //coroutines
        implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:${rootProject.extra["coroutines_android"]}")
        implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:${rootProject.extra["coroutines_android"]}")

    //workmanager
        implementation("androidx.work:work-runtime-ktx:2.9.0")

    //Jetpack Compose Integration
    //live-data & view-model & navigation
        implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")      //Optional - Integration with ViewModels
        implementation("androidx.compose.runtime:runtime-livedata:1.6.7")                 // Optional - Integration with LiveData
        implementation("androidx.lifecycle:lifecycle-runtime-compose:2.7.0")

    //navigation
        implementation("androidx.navigation:navigation-compose:${rootProject.extra["compose_navigation"]}")
        implementation("androidx.navigation:navigation-common-ktx:${rootProject.extra["compose_navigation"]}")

    //firebase
        implementation(platform("com.google.firebase:firebase-bom:33.0.0"))
        implementation("com.google.firebase:firebase-analytics-ktx")
        implementation("com.google.firebase:firebase-crashlytics-ktx")
        implementation("com.google.firebase:firebase-auth-ktx")
        implementation("com.google.firebase:firebase-firestore-ktx")

    //Google play services
        implementation("com.google.android.gms:play-services-auth:21.2.0")

    //hilt
        implementation("com.google.dagger:hilt-android:${rootProject.extra["hilt_version"]}")
        implementation("androidx.hilt:hilt-navigation-compose:1.2.0")
        implementation("androidx.hilt:hilt-work:1.2.0")
        ksp("com.google.dagger:hilt-compiler:${rootProject.extra["hilt_version"]}")

    //room
        implementation("androidx.room:room-runtime:${rootProject.extra["room_version"]}")       //relacionado con la compilacion
        implementation("androidx.room:room-ktx:${rootProject.extra["room_version"]}")           //compatibilidad para corrutinas destinada a las transacciones de base de datos
        ksp("androidx.room:room-compiler:${rootProject.extra["room_version"]}")
        // optional - Paging 3 Integration
        //implementation("androidx.room:room-paging:${rootProject.extra["room_version"]}")

    //appsearch
        /*val appsearch_version = "1.1.0-alpha03"
        implementation("androidx.appsearch:appsearch:$appsearch_version")
        implementation("androidx.appsearch:appsearch-local-storage:$appsearch_version")
        implementation("androidx.appsearch:appsearch-platform-storage:$appsearch_version")*/ //android +12

    //compose : such as input and measurement/layout
        implementation(platform("androidx.compose:compose-bom:2024.03.00"))
        implementation("androidx.compose.ui:ui")
        implementation("androidx.compose.ui:ui-graphics")
        implementation("androidx.compose.ui:ui-tooling-preview")
        implementation("androidx.compose.ui:ui-util")

    //material
        //implementation("androidx.compose.material3:material3")
        //implementation("androidx.compose.material3:material3:1.3.0-alpha06")
        implementation("androidx.compose.material3:material3:1.3.0-beta02")
        implementation("androidx.compose.material3:material3-window-size-class")
        implementation("androidx.compose.material3:material3-adaptive:1.0.0-alpha06")
        //implementation("androidx.compose.material3:material3-adaptive-navigation-suite:1.0.0-alpha05")
        implementation("androidx.compose.material:material-icons-extended-android:1.6.7")

    //splash-screen
        implementation("androidx.core:core-splashscreen:1.0.1")
        implementation("com.google.accompanist:accompanist-systemuicontroller:0.33.2-alpha")

    //lottie
        implementation("com.airbnb.android:lottie-compose:6.4.0")

    //compatibilidad para componentes apis infereriores
        //coreLibraryDesugaring ("com.android.tools:desugar_jdk_libs:2.0.4")

    //Logs
        implementation("com.jakewharton.timber:timber:5.0.1")

    //testing
        testImplementation("junit:junit:4.13.2")
        androidTestImplementation("androidx.test.ext:junit:1.1.5")
        androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")

        androidTestImplementation(platform("androidx.compose:compose-bom:2024.03.00"))
        androidTestImplementation("androidx.compose.ui:ui-test-junit4")
        debugImplementation("androidx.compose.ui:ui-tooling")
        debugImplementation("androidx.compose.ui:ui-test-manifest")
}
pluginManagement {
    val flutterSdkPath =
        run {
            val properties = java.util.Properties()
            file("local.properties").inputStream().use { properties.load(it) }
            val flutterSdkPath = properties.getProperty("flutter.sdk")
            require(flutterSdkPath != null) { "flutter.sdk not set in local.properties" }
            flutterSdkPath
        }

    includeBuild("$flutterSdkPath/packages/flutter_tools/gradle")

    repositories {
        // Resolve Android Gradle Plugin from Google's official Maven repository first.
        google()
        mavenCentral()
        gradlePluginPortal()
        // Fallback mirror for Google artifacts; do not route AGP through Flutter's storage mirror.
        maven { url = uri("https://maven.aliyun.com/repository/google") }
    }

    // Resolve Android plugin IDs directly to the official Google Maven artifact.
    resolutionStrategy {
        eachPlugin {
            if (requested.id.id == "com.android.application" ||
                requested.id.id == "com.android.library") {
                useModule("com.android.tools.build:gradle:${requested.version}")
            }
        }
    }
}

plugins {
     id("dev.flutter.flutter-plugin-loader") version "1.0.0"
    id("com.android.application") version "8.11.1" apply false
    id("org.jetbrains.kotlin.android") version "2.2.20" apply false
}

// إضافة هذا الجزء في النهاية لتوجيه المكتبات الخاصة بالتطبيق أيضاً
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.PREFER_SETTINGS)
    repositories {
        google()
        mavenCentral()
        // Official Flutter engine artifacts repository; avoids the unreliable China mirror.
        maven { url = uri("https://storage.googleapis.com/download.flutter.io") }
    }
}

include(":app")
plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidKotlinMultiplatformLibrary)
    alias(libs.plugins.androidxRoom)
    alias(libs.plugins.ksp)
}

kotlin {
    jvmToolchain(21)

    iosX64()
    iosArm64()
    iosSimulatorArm64()

    compilerOptions {
        freeCompilerArgs.add("-Xexpect-actual-classes")
    }

    androidLibrary {
        namespace = "com.rlatapy.local"
        compileSdk = 36
        minSdk = 24

        withDeviceTest {
            instrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
            execution = "HOST"
        }

        withHostTest {
            isIncludeAndroidResources = true
        }
    }

    /*
        Legacy plugin below ->
        android {
            sourceSets {
                // Adds exported schema location as test app assets.
                getByName("androidTest").assets.srcDir("$projectDir/schemas")
            }
        }
     */

    sourceSets {
        commonMain.dependencies {
            implementation(libs.androidxRoomRuntime)
            implementation(libs.androidxSqliteBundled)
        }
        commonTest.dependencies {
            implementation(project.dependencies.platform(libs.kotlinxCoroutineBom))
            implementation(libs.kotlinTest)
            implementation(libs.kotlinxCoroutineTest)
            implementation(libs.roomTesting)
        }
        getByName("androidDeviceTest").dependencies {
            implementation(libs.androidxTestRunner)
            implementation(libs.kotlinTest)
            implementation(libs.room.testing.android)
        }
        getByName("androidHostTest").dependencies {
            implementation(libs.androidxTestRunner)
            implementation(libs.kotlinTest)
            implementation(libs.robolectric)
        }
    }
}

dependencies {
    add("kspAndroid", libs.androidxRoomCompiler)
    add("kspIosArm64", libs.androidxRoomCompiler)
    add("kspIosSimulatorArm64", libs.androidxRoomCompiler)
    add("kspIosX64", libs.androidxRoomCompiler)
}

room {
    schemaDirectory("$projectDir/schemas")
}

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
    id("org.jetbrains.kotlin.plugin.serialization")
}

// One source of truth for both prototypes: the stops, the guards, the knowledge base and the test questions.
val contenutiJson: File = rootProject.file("../shared/contenuti.json")

android {
    namespace = "it.prossimafermata.proto"
    compileSdk = 36

    defaultConfig {
        applicationId = "it.prossimafermata.proto"
        minSdk = 26          // java.time and adaptive icons; the Live Update itself needs Android 16 (API 36)
        targetSdk = 36
        versionCode = 1
        versionName = "0.1"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    buildFeatures {
        compose = true
    }
    androidResources {
        noCompress += listOf("json")
    }
    testOptions {
        // The JVM test reads the same file the app packages, so a change to the shared content re-runs it.
        unitTests.all { test ->
            test.systemProperty("contenuti.json", contenutiJson.absolutePath)
            test.inputs.file(contenutiJson)
        }
    }
}

kotlin {
    compilerOptions { jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17) }
}

/** Copies prototipo/shared/contenuti.json into a generated assets folder at build time: never a hand copy. */
abstract class CopiaContenuti : DefaultTask() {
    @get:InputFile
    abstract val sorgente: RegularFileProperty

    @get:OutputDirectory
    abstract val cartella: DirectoryProperty

    @TaskAction
    fun copia() {
        sorgente.get().asFile.copyTo(cartella.get().file("contenuti.json").asFile, overwrite = true)
    }
}

val copiaContenuti = tasks.register<CopiaContenuti>("copiaContenuti") {
    sorgente.set(contenutiJson)
}

androidComponents {
    onVariants { variant ->
        variant.sources.assets?.addGeneratedSourceDirectory(copiaContenuti, CopiaContenuti::cartella)
    }
}

dependencies {
    val composeBom = platform("androidx.compose:compose-bom:2026.03.00")
    implementation(composeBom)
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-core")
    implementation("androidx.activity:activity-compose:1.12.0")
    implementation("androidx.core:core-ktx:1.17.0")
    // Pinned to the versions in the local Gradle cache, so the whole graph resolves with --offline.
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.10.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.10.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.11.0")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.9.0")

    testImplementation("junit:junit:4.13.2")
}

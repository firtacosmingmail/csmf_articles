plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "ro.csmf.blog"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "ro.csmf.blog"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
}

// Reads figma-tokens.json (in the W3C DTCG design tokens format a Figma
// tokens plugin exports) and writes it out as plain Kotlin objects. Re-run
// with `./gradlew generateDesignTokens` whenever the token file changes;
// assembleDebug depends on it so it never goes stale silently.
tasks.register("generateDesignTokens") {
    val tokensFile = rootProject.file("figma-tokens.json")
    val outputFile = file("src/main/java/ro/csmf/blog/tokens/Tokens.kt")

    inputs.file(tokensFile)
    outputs.file(outputFile)

    doLast {
        @Suppress("UNCHECKED_CAST")
        val tokens = groovy.json.JsonSlurper().parse(tokensFile) as Map<String, Any>
        val colors = tokens["color"] as Map<String, Map<String, String>>
        val spacing = tokens["spacing"] as Map<String, Map<String, String>>
        val typography = tokens["typography"] as Map<String, Map<String, Any>>

        fun px(dimension: String) = dimension.removeSuffix("px")

        fun fontWeightFor(name: String) = when (name) {
            "Bold" -> "FontWeight.Bold"
            "SemiBold" -> "FontWeight.SemiBold"
            else -> "FontWeight.Normal"
        }

        val source = buildString {
            appendLine("package ro.csmf.blog.tokens")
            appendLine()
            appendLine("// GENERATED FILE — do not edit by hand.")
            appendLine("// Run ./gradlew generateDesignTokens after changing figma-tokens.json.")
            appendLine()
            appendLine("import androidx.compose.ui.graphics.Color")
            appendLine("import androidx.compose.ui.text.TextStyle")
            appendLine("import androidx.compose.ui.text.font.FontWeight")
            appendLine("import androidx.compose.ui.unit.dp")
            appendLine("import androidx.compose.ui.unit.sp")
            appendLine()
            appendLine("object DesignColors {")
            colors.forEach { (name, token) ->
                val hex = token.getValue("\$value").removePrefix("#")
                appendLine("    val $name = Color(0xFF$hex)")
            }
            appendLine("}")
            appendLine()
            appendLine("object DesignSpacing {")
            spacing.forEach { (name, token) ->
                appendLine("    val $name = ${px(token.getValue("\$value"))}.dp")
            }
            appendLine("}")
            appendLine()
            appendLine("object DesignTypography {")
            typography.forEach { (name, token) ->
                @Suppress("UNCHECKED_CAST")
                val value = token.getValue("\$value") as Map<String, String>
                val weight = fontWeightFor(value.getValue("fontWeight"))
                val size = px(value.getValue("fontSize"))
                appendLine("    val $name = TextStyle(fontWeight = $weight, fontSize = $size.sp)")
            }
            appendLine("}")
        }

        outputFile.parentFile.mkdirs()
        outputFile.writeText(source)
    }
}

tasks.named("preBuild") {
    dependsOn("generateDesignTokens")
}
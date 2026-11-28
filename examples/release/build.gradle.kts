plugins {
    java
    kotlin("jvm") version "2.5.0-RC2"
    kotlin("plugin.jpa") version "2.5.0-RC2"
    kotlin("plugin.lombok") version "2.5.0-RC2"
}

repositories { mavenCentral() }

sourceSets.create("broken") {
    compileClasspath += sourceSets.main.get().output + sourceSets.main.get().compileClasspath
}

dependencies {
    implementation("jakarta.persistence:jakarta.persistence-api:3.2.0")
    implementation("jakarta.validation:jakarta.validation-api:3.1.1")
    implementation("org.jetbrains:annotations:26.0.2")
    implementation("org.slf4j:slf4j-api:2.0.17")
    runtimeOnly("org.slf4j:slf4j-simple:2.0.17")
    compileOnly("org.projectlombok:lombok:1.18.42")
    annotationProcessor("org.projectlombok:lombok:1.18.42")
    "brokenCompileOnly"("org.projectlombok:lombok:1.18.42")
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll(
            "-Xcollection-literals",
            "-Xexplicit-context-arguments",
            "-Xcompanion-blocks-and-extensions",
            "-Xfull-value-classes",
            "-Xstrict-equality-for-structural-classes",
            "-Xcontext-sensitive-resolution",
        )
    }
}

tasks.named<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>("compileBrokenKotlin") {
    compilerOptions.freeCompilerArgs.add("-Xname-based-destructuring=name-mismatch")
}

tasks.register<JavaExec>("runExample") {
    classpath = sourceSets.main.get().runtimeClasspath
    mainClass.set(providers.gradleProperty("main"))
}

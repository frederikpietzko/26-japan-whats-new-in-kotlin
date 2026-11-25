plugins { kotlin("jvm") version "2.5.20-dev-4223" }

repositories {
    maven("https://redirector.kotlinlang.org/maven/bootstrap")
    mavenCentral()
}

dependencies {
    implementation("org.springframework:spring-web:7.0.1")
    implementation("org.springframework:spring-context:7.0.1")
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll(
            "-Xrich-errors",
            "-XXLanguage:+LateinitVals",
            "-XXLanguage:+ExplicitInlineValueClassesSyntax",
        )
    }
}

tasks.register<JavaExec>("runExample") {
    classpath = sourceSets.main.get().runtimeClasspath
    mainClass.set(providers.gradleProperty("main"))
}

plugins { kotlin("jvm") version "2.5.0-RC2" }

repositories { mavenCentral() }

kotlin {
    compilerOptions.freeCompilerArgs.add("-Xname-based-destructuring=complete")
}

tasks.register<JavaExec>("runExample") {
    classpath = sourceSets.main.get().runtimeClasspath
    mainClass.set("UsersKt")
}

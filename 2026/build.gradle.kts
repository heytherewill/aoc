plugins {
    scala
    application
}

group = "com.heytherewill"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

val scalaVersion = "3.9.0"

dependencies {
    implementation("org.scala-lang:scala3-library_3:$scalaVersion")
    testImplementation("org.scalatest:scalatest_3:3.2.19")
}

tasks.test {
    useJUnitPlatform()
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(18))
    }
}

application {
    mainClass.set("com.heytherewill.Main")
}

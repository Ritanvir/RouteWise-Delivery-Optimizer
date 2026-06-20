plugins {
    kotlin("jvm") version "2.4.0"
    application
}

group = "dev.parves"
version = "1.0.0"

kotlin {
    jvmToolchain(21)
}

application {
    mainClass.set("dev.parves.routewise.MainKt")
}

dependencies {
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}

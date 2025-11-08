plugins {
    kotlin("jvm") version "1.9.22"
    application
}

group = "com.simstring"
version = "1.0.0"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    testImplementation("junit:junit:4.13.2")
}

tasks.test {
    useJUnit()
}

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

tasks.compileKotlin {
    kotlinOptions.jvmTarget = "21"
}

application {
    mainClass.set("com.simstring.DemoKt")
}

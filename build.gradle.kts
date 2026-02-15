plugins {
    id("java")
    id("io.qameta.allure") version "2.12.0"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.seleniumhq.selenium:selenium-java:4.39.0")
    implementation("io.github.bonigarcia:webdrivermanager:5.9.2")
    implementation("org.testng:testng:7.10.2")
    implementation("org.apache.logging.log4j:log4j-api:2.23.1")
    implementation("org.apache.logging.log4j:log4j-core:2.23.1")
    testImplementation("io.qameta.allure:allure-testng:2.27.0")
}

tasks.test {
    useTestNG {
        suites("src/test/resources/testng.xml")
    }
}

allure {
    version = "2.27.0"
    adapter {
        autoconfigure = true
    }
}
plugins {
    id("java")
}

group = "org.home"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")

    testImplementation("com.codeborne:selenide:7.16.0")
    testImplementation("com.github.javafaker:javafaker:1.0.2")
    testImplementation("org.slf4j:slf4j-simple:2.0.3")

    testImplementation("mysql:mysql-connector-java:8.0.33")
    testImplementation("commons-dbutils:commons-dbutils:1.8.1")

    testCompileOnly("org.projectlombok:lombok:1.18.36")
    testAnnotationProcessor("org.projectlombok:lombok:1.18.36")

    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()

    systemProperty("selenide.headless", System.getProperty("selenide.headless"))
    systemProperty(
        "chromeoptions.prefs",
        System.getProperty("chromeoptions.prefs", "profile.password_manager_leak_detection=false")
    )
}

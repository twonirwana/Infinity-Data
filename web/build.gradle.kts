plugins {
    id("java")
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("io.javalin:javalin:7.3.0")
    implementation("io.javalin:javalin-rendering-thymeleaf:7.3.0")
    implementation("io.javalin:javalin-micrometer:7.3.0")
    implementation("io.micrometer:micrometer-registry-prometheus:1.18.1")
    implementation("org.thymeleaf:thymeleaf:3.1.8.RELEASE")
    implementation("org.apache.commons:commons-text:1.15.0")

    implementation(project(":data"))
    implementation(project(":app"))
    implementation("org.slf4j:slf4j-api:2.0.20")
    implementation("ch.qos.logback:logback-classic:1.6.10")
    compileOnly("org.projectlombok:lombok:1.18.48")
    annotationProcessor("org.projectlombok:lombok:1.18.48")
    implementation("com.google.guava:guava:33.8.0-jre")
    implementation("io.avaje:avaje-config:5.2")
    implementation("io.avaje:avaje-applog-slf4j:1.2")

    testImplementation(platform("org.junit:junit-bom:6.1.3"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation("com.microsoft.playwright:playwright:1.66.1")
    testImplementation("com.github.romankh3:image-comparison:4.4.0")
    testImplementation("org.assertj:assertj-core:3.27.7")
    testImplementation("org.testcontainers:testcontainers:2.0.5")
    testImplementation("org.testcontainers:junit-jupiter:1.21.4")

}

tasks.test {
    useJUnitPlatform()
    maxHeapSize = "2g"
}
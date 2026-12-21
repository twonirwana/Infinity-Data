plugins {
    id("java")
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(project(":data:api"))
    implementation("org.apache.commons:commons-text:1.15.0")

    implementation("org.slf4j:slf4j-api:2.0.20")
    implementation("ch.qos.logback:logback-classic:1.6.10")
    compileOnly("org.projectlombok:lombok:1.18.48")
    annotationProcessor("org.projectlombok:lombok:1.18.48")
    implementation("com.google.guava:guava:33.8.0-jre")
    implementation("com.google.code.gson:gson:2.15.0")
    implementation("io.micrometer:micrometer-core:1.18.1")
    implementation("io.avaje:avaje-config:5.2")
    implementation("io.avaje:avaje-applog-slf4j:1.2")
    implementation("org.apache.commons:commons-csv:1.14.1")
    implementation("com.twelvemonkeys.imageio:imageio-core:3.15.3")
    implementation("com.twelvemonkeys.imageio:imageio-metadata:3.15.3")
    implementation("com.twelvemonkeys.imageio:imageio-webp:3.15.3")

    implementation("tools.jackson.core:jackson-core:3.3.1")
    implementation("com.fasterxml.jackson.core:jackson-annotations:2.23")
    implementation("tools.jackson.core:jackson-databind:3.3.1")

    testImplementation(platform("org.junit:junit-bom:6.1.3"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation("org.assertj:assertj-core:3.27.7")
}

tasks.test {
    useJUnitPlatform()
}

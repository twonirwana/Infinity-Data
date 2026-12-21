plugins {
    id("java")
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(project(":data"))
    implementation("org.apache.commons:commons-text:1.15.0")

    implementation("org.slf4j:slf4j-api:2.0.20")
    implementation("ch.qos.logback:logback-classic:1.6.10")
    implementation("org.apache.commons:commons-csv:1.14.1")
    compileOnly("org.projectlombok:lombok:1.18.48")
    annotationProcessor("org.projectlombok:lombok:1.18.48")
    implementation("com.google.guava:guava:33.8.0-jre")
    implementation("org.thymeleaf:thymeleaf:3.1.7.RELEASE")

    implementation("com.twelvemonkeys.imageio:imageio-core:3.15.3")
    implementation("com.twelvemonkeys.imageio:imageio-metadata:3.15.3")
    implementation("com.twelvemonkeys.imageio:imageio-webp:3.15.3")

    testImplementation(project(":data:core"))
    testImplementation(platform("org.junit:junit-bom:6.1.3"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation("org.assertj:assertj-core:3.27.7")
}

tasks.test {
    useJUnitPlatform()
}

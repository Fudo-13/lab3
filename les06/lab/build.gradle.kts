plugins {
    id("java")
    application
}

group = "ru.bsuedu.cad.lab"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.springframework:spring-context:6.2.2")
    implementation("org.springframework:spring-jdbc:6.2.2")
    implementation("com.h2database:h2:2.3.232")
    implementation("ch.qos.logback:logback-classic:1.5.16")
    implementation("org.springframework:spring-aop:6.2.2")
    implementation("jakarta.annotation:jakarta.annotation-api:3.0.0")
    implementation("org.aspectj:aspectjweaver:1.9.22.1")

    testImplementation("org.junit.jupiter:junit-jupiter:5.10.0")
}

tasks.test {
    useJUnitPlatform()
}

application {
    mainClass = "ru.bsuedu.cad.lab.Main"
}
plugins {
    kotlin("plugin.spring")
    id("io.spring.dependency-management")
}

dependencyManagement {
    imports {
        mavenBom("org.springframework.boot:spring-boot-dependencies:4.2.0")
    }
}

dependencies {
    api("software.amazon.awssdk:s3:2.60.4")
    implementation("org.springframework.boot:spring-boot-starter")
}

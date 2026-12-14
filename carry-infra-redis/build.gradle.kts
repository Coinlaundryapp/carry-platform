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
    api("org.springframework.boot:spring-boot-starter-data-redis")

    testImplementation("io.mockk:mockk:1.14.13")
    testImplementation("org.assertj:assertj-core:3.27.7")
}

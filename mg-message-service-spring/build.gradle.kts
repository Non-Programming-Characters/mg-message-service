dependencies {

    implementation(rootProject.libs.springframework.spring.boot.starter.actuator)
    implementation(rootProject.libs.springframework.spring.boot.starter.security)
    implementation(rootProject.libs.springframework.spring.boot.starter.data.jpa)
    implementation(rootProject.libs.springframework.spring.boot.starter.web)
    implementation(rootProject.libs.springframework.spring.boot.starter.web.websocket)
    implementation(rootProject.libs.springframework.spring.boot.starter.cache)
    implementation(rootProject.libs.springframework.spring.boot.starter.validation)
    implementation(rootProject.libs.springframework.spring.boot.starter.test)

    implementation(rootProject.libs.loki.loki.logback.appender)

    implementation(rootProject.libs.flywaydb.flyway.core)
    implementation(rootProject.libs.flywaydb.flyway.database.postgresql)

    implementation(rootProject.libs.springframework.spring.boot.eureka.client)

    implementation(rootProject.libs.springframework.spring.boot.kafka)

    implementation(libs.springdoc.springdoc.openapi.starter.webmvc.ui)

    runtimeOnly(rootProject.libs.postgresql.postgresql)

    implementation(rootProject.libs.springframework.spring.boot.starter.actuator)

    testImplementation("org.mockito:mockito-core")
    testImplementation("org.mockito:mockito-junit-jupiter")
    testImplementation("org.junit.jupiter:junit-jupiter-api")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine")

    listOf(
        "mg-message-service-common",
        "mg-message-service-common-jpa",

        "mg-message-service-message",
        "mg-message-service-message-spring-jpa-adapter",
        "mg-message-service-message-spring-rest-adapter",

        "mg-message-service-chat",
        "mg-message-service-chat-spring-jpa-adapter",
        "mg-message-service-chat-spring-rest-adapter",

        "mg-message-service-profile-snapshot",
        "mg-message-service-profile-snapshot-spring-kafka-adapter",
        "mg-message-service-profile-snapshot-spring-jpa-adapter",

        "mg-message-service-chat-websocket-spring-websocket-adapter",
        "mg-message-service-chat-websocket",
        "mg-message-service-chat-websocket-spring-rest-adapter"
    ).forEach {
        implementation(project(":$it"))
    }
}

tasks.withType<Test> {

    useJUnitPlatform()

    testLogging {
        events("passed", "skipped", "failed")
    }
}
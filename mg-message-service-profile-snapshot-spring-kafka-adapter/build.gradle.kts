dependencies {
    implementation(rootProject.libs.springframework.spring.boot.kafka)

    implementation(rootProject.libs.jackson.core.core)
    implementation(rootProject.libs.jackson.core.databind)
    implementation(rootProject.libs.jackson.datatype.jsr310)

    implementation(project(":mg-message-service-profile-snapshot"))

    implementation(project(":mg-message-service-common"))
}
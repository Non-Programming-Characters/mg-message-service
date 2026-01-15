dependencies {
    implementation(rootProject.libs.springframework.spring.boot.starter.web)

    implementation(project(":mg-message-service-chat"))
    implementation(project(":mg-message-service-message"))

    implementation(project(":mg-message-service-common"))
}
dependencies {
    implementation(rootProject.libs.springframework.spring.boot.starter.web)

    implementation(project(":mg-message-service-common"))

    implementation(project(":mg-message-service-chat-privacy-setting"))
}
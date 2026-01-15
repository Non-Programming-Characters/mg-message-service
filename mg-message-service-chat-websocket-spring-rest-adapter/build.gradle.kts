dependencies {
    implementation(rootProject.libs.springframework.spring.boot.starter.web)
    implementation(rootProject.libs.springframework.spring.boot.starter.web.websocket)

    implementation(project(":mg-message-service-chat-websocket"))
    implementation(project(":mg-message-service-chat"))

    implementation(project(":mg-message-service-common"))
}
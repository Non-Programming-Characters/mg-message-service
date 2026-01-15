dependencies {
    implementation(rootProject.libs.springframework.spring.boot.starter.data.jpa)

    implementation(project(":mg-message-service-common"))
    implementation(project(":mg-message-service-common-jpa"))

    implementation(project(":mg-message-service-chat-privacy-setting"))
}
rootProject.name = "mg-message-service"

listOf(
    "mg-message-service-common",
    "mg-message-service-common-jpa",

    "mg-message-service-spring",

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
    include(it)
}
include("mg-message-service-chat-privacy-setting")
include("mg-message-service-chat-privacy-setting")
include("mg-message-service-chat-privacy-setting-spring-jpa-adapter")
include("mg-message-service-chat-privacy-setting-spring-rest-adapter")
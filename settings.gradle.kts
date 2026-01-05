rootProject.name = "mg-message-service"

listOf(
    "mg-message-service-common",
    "mg-message-service-common-jpa",

    "mg-message-service-spring",

    "mg-message-service-message",
    "mg-message-service-message-spring-jpa-adapter",
    "mg-message-service-message-spring-rest-adapter",

    "mg-message-service-user-snapshot",
    "mg-message-service-user-snapshot-spring-kafka-adapter",
    "mg-message-service-user-snapshot-spring-jpa-adapter"
).forEach {
    include(it)
}
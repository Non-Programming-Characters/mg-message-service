package ru.solomka.message.spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "ru.solomka.message")
public class MgMessageService {

    public static void main(String[] args) {
        SpringApplication.run(MgMessageService.class, args);
    }
}
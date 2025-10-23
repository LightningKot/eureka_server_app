package com.example;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
//Eureka Server - это сервер обнаружения сервисов (Service Discovery Server) в микросервисной архитектуре.
public class EurekaServerApp {
    public static void main(String[] args) {
        //🏰 Eureka Server - Сервер обнаружения сервисов
        SpringApplication.run(EurekaServerApp.class, args);
    }
}
package com.recreo.bootstrap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.recreo")
public class RecreoApplication {

    public static void main(String[] args) {
        SpringApplication.run(RecreoApplication.class, args);
    }
}

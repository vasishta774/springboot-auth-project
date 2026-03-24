package com.busybrains.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class BackendApplication {

    public static void main(String[] args) {

        // 🔐 Generate encrypted passwords (RUN ONCE)
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        

        SpringApplication.run(BackendApplication.class, args);
    }
}

package com.sciatta.java.dist.web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Created by Rain on 2026/12/12<br>
 * All Rights Reserved(C) 2017 - 2026 SCIATTA <br> <p/>
 * DistWebApplication
 */
@SpringBootApplication(scanBasePackages = "com.sciatta.java.dist")
public class DistWebApplication {
    public static void main(String[] args) {
        SpringApplication.run(DistWebApplication.class, args);
    }
}

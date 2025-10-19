package com.bachir.gcm;

import org.springframework.boot.SpringApplication;

public class TestGamingCenterBackendApplication {

    public static void main(String[] args) {
        SpringApplication.from(GamingCenterBackendApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}

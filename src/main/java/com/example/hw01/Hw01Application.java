package com.example.hw01;

import com.example.hw01.service.OtelBatchExporterConfigService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Hw01Application implements CommandLineRunner {

    private final OtelBatchExporterConfigService configService;

    public Hw01Application(OtelBatchExporterConfigService configService) {
        this.configService = configService;
    }

    public static void main(String[] args) {
        SpringApplication.run(Hw01Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        configService.verifyOtlpConnectionAndDefenseParams();
    }
}
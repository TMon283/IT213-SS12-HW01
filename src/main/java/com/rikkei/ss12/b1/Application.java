package com.rikkei.ss12.b1;

import com.rikkei.ss12.b1.service.McpTransportEvaluator;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Map;

@SpringBootApplication
public class Application implements CommandLineRunner {

    private final McpTransportEvaluator evaluator;

    public Application(McpTransportEvaluator evaluator) {
        this.evaluator = evaluator;
    }

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=================================================");
        System.out.println("   MCP TRANSPORT EVALUATION REPORT - BÀI 1 (SS12)");
        System.out.println("=================================================");
        Map<String, Object> report = evaluator.evaluateTransports();
        report.forEach((k, v) -> System.out.println(k.toUpperCase() + ": " + v));
        System.out.println("=================================================");
    }
}

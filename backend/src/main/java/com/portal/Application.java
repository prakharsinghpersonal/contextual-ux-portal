package com.portal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
@RestController
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
        System.out.println("ContextualUX Backend Started...");
    }

    @GetMapping("/api/context")
    public Map<String, String> getContext() {
        // Mock contextual data retrieval from PostgreSQL
        Map<String, String> context = new HashMap<>();
        context.put("userSegment", "Premium");
        context.put("theme", "Dark Mode");
        context.put("recommendationType", "Adaptive");
        return context;
    }
}

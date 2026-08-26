package com.rikkei.ss12.b1;

import com.rikkei.ss12.b1.service.McpTransportEvaluator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class McpTransportEvaluatorTest {

    @Autowired
    private McpTransportEvaluator evaluator;

    @Test
    @DisplayName("McpTransportEvaluator correctly returns evaluation metrics for Stdio and SSE")
    void testEvaluateTransports() {
        Map<String, Object> report = evaluator.evaluateTransports();
        assertNotNull(report);
        assertNotNull(report.get("stdio"));
        assertNotNull(report.get("sseHttp"));
    }
}

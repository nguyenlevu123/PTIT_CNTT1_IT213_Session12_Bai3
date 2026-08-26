package com.rikkei.ss12.b3;

import com.rikkei.ss12.b3.tool.CustomerAccountMcpTool;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Map;

@SpringBootApplication
public class Application implements CommandLineRunner {

    private final CustomerAccountMcpTool mcpTool;

    public Application(CustomerAccountMcpTool mcpTool) {
        this.mcpTool = mcpTool;
    }

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=================================================");
        System.out.println("   PII MASKING MCP TOOL DEMONSTRATION - BÀI 3 (SS12)");
        System.out.println("=================================================");

        Map<String, Object> result = mcpTool.getCustomerAccountInfo("190312345678", "036123456789", "9988");
        result.forEach((k, v) -> System.out.println(" - " + k + ": " + v));
        System.out.println("=================================================");
    }
}

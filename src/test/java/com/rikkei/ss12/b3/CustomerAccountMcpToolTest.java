package com.rikkei.ss12.b3;

import com.rikkei.ss12.b3.tool.CustomerAccountMcpTool;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class CustomerAccountMcpToolTest {

    @Autowired
    private CustomerAccountMcpTool mcpTool;

    @Test
    @DisplayName("CustomerAccountMcpTool correctly redacts PII before returning data to LLM")
    void testGetCustomerAccountInfoMasked() {
        Map<String, Object> response = mcpTool.getCustomerAccountInfo("190312345678", "036123456789", "1234");
        assertNotNull(response);
        assertEquals("1903****5678", response.get("accountNumber"));
        assertEquals("036*******89", response.get("nationalId"));
        assertEquals("VERIFIED_SECRET_******", response.get("pinStatus"));
    }
}

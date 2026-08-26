package com.rikkei.ss12.b3.tool;

import com.rikkei.ss12.b3.util.McpPiiMasker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CustomerAccountMcpTool {

    private static final Logger log = LoggerFactory.getLogger(CustomerAccountMcpTool.class);

    public Map<String, Object> getCustomerAccountInfo(String rawAccountNumber, String rawNationalId, String rawPin) {
        log.info("[MCP TOOL EXECUTION] Retrieving account info for account={}", McpPiiMasker.maskAccountNumber(rawAccountNumber));

        // Refactored response payload: 100% PII masked before returning to LLM
        return Map.of(
                "status", "SUCCESS",
                "accountNumber", McpPiiMasker.maskAccountNumber(rawAccountNumber),
                "nationalId", McpPiiMasker.maskNationalId(rawNationalId),
                "pinStatus", "VERIFIED_SECRET_" + McpPiiMasker.maskSecret(rawPin),
                "accountType", "SAVINGS_PREMIUM",
                "currency", "VND"
        );
    }
}

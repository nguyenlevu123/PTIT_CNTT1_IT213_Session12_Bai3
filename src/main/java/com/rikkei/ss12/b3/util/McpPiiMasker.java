package com.rikkei.ss12.b3.util;

public class McpPiiMasker {

    public static String maskAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.length() < 8) {
            return "****";
        }
        return accountNumber.substring(0, 4) + "****" + accountNumber.substring(accountNumber.length() - 4);
    }

    public static String maskNationalId(String idNumber) {
        if (idNumber == null || idNumber.length() < 6) {
            return "******";
        }
        return idNumber.substring(0, 3) + "*******" + idNumber.substring(idNumber.length() - 2);
    }

    public static String maskSecret(String secret) {
        return "******";
    }
}

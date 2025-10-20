package com.java.loan.util;

public final class ClientTypeUtil {
    private ClientTypeUtil() {}

    public enum ClientType { INDIVIDUAL, BUSINESS_INDIVIDUAL, CORPORATION }

    public static ClientType fromClientId(String clientId) {
        if (clientId == null || clientId.length() < 2)
            throw new IllegalArgumentException("Invalid clientId: " + clientId);
        switch (clientId.substring(0, 2).toUpperCase()) {
            case "CI": return ClientType.INDIVIDUAL;
            case "BI": return ClientType.BUSINESS_INDIVIDUAL;
            case "BC": return ClientType.CORPORATION;
            default: throw new IllegalArgumentException("Unknown clientId prefix: " + clientId);
        }
    }
}

package com.java.loan.util;

public final class S3KeyBuilder {
    private S3KeyBuilder(){}

    public static String loanCode(long loanId) {
        return "L-%05d".formatted(loanId);
    }

    public static String safe(String s) {
        return s == null ? "file" : s.replaceAll("[^A-Za-z0-9._-]", "_");
    }

    public static String build(String clientId, long loanId, String folder, String unique, String originalName) {
        return String.join("/",
                clientId,
                loanCode(loanId),
                folder == null ? "uncategorized" : folder,
                unique + "_" + safe(originalName)
        );
    }
}

package com.java.loan.dto.loan;

import lombok.Value;

@Value
public class RequirementsViewDTO {
    Long loanId;
    String loanType;
    String clientType;
    java.util.List<GroupDTO> groups;

    @Value
    public static class GroupDTO {
        String code;
        String name;
        String slug;
        java.util.List<ItemDTO> items;
    }

    @Value
    public static class ItemDTO {
        String code;
        String name;
        boolean mandatory;
        boolean multiUpload;
        int minFiles;
        int maxFiles;
        String acceptedMime;
        Long uploadedCount;
    }
}


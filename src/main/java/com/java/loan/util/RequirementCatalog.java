package com.java.loan.util;

import lombok.Data;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RequirementCatalog {

    @Data
    public static class Item {
        String code;
        String name;
        boolean mandatory = true;
        boolean multiUpload = false;
        Integer minFiles = 0;
        Integer maxFiles = 1;
        String acceptedMime;
    }

    @Data
    public static class Group {
        String code;
        String name;
    String slug;
        List<Item> items = List.of();
    }

    @Data public static class Template {
        String loanType;
        String clientType;
        Integer version = 1;
        List<Group> groups = List.of();
    }

    private final java.util.Map<String,Template> index = new java.util.HashMap<>();

    public RequirementCatalog() throws java.io.IOException {
        var om = new com.fasterxml.jackson.databind.ObjectMapper(new com.fasterxml.jackson.dataformat.yaml.YAMLFactory());
        var resolver = new PathMatchingResourcePatternResolver();
        for (var r : resolver.getResources("classpath:/requirements/*.y{a,}ml")) {
            Template t = om.readValue(r.getInputStream(), Template.class);
            index.put(key(t.getLoanType(), t.getClientType()), t);
        }
    }

    private String key(String loanType, String clientType) {
        return (loanType + "__" + clientType).toUpperCase();
    }

    public Template template(String loanType, String clientType) {
        var t = index.get(key(loanType, clientType));
        if (t == null) throw new IllegalArgumentException("No requirements for " + loanType + "/" + clientType);
        return t;
    }

    public String groupSlugOfItem(Template t, String itemCode) {
        for (var g : t.getGroups())
            for (var i : g.getItems())
                if (i.getCode().equalsIgnoreCase(itemCode)) return g.getSlug();
        throw new IllegalArgumentException("Unknown itemCode: " + itemCode);
    }

    public Item findItem(Template t, String itemCode) {
        for (var g : t.getGroups())
            for (var i : g.getItems())
                if (i.getCode().equalsIgnoreCase(itemCode)) return i;
        throw new IllegalArgumentException("Unknown itemCode: " + itemCode);
    }
}


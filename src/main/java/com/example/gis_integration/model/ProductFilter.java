package com.example.gis_integration.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

@Data
@Builder
public class ProductFilter {
    private String cis;
    private String gtin;
    private String status;
    private LocalDateTime emissionDateFrom;
    private LocalDateTime emissionDateTo;
    private Integer limit;
    private String order;
    private String orderColumn;
    private Map<String, String> params;

    public Map<String, Object> getParams() {
        Map<String, Object> params = new HashMap<>();
        if (cis != null) params.put("cis", cis);
        if (gtin != null) params.put("gtin", gtin);
        if (status != null) params.put("cisStatus", status);
        if (emissionDateFrom != null) {
            params.put("emissionDateFrom", formatDate(emissionDateFrom));
        }
        if (emissionDateTo != null) {
            params.put("emissionDateTo", formatDate(emissionDateTo));
        }
        if (limit != null) params.put("limit", limit);
        if (order != null) params.put("order", order);
        if (orderColumn != null) params.put("orderColumn", orderColumn);
        return params;
    }

    private String formatDate(LocalDateTime date) {
        return date.format(DateTimeFormatter.ISO_INSTANT);
    }

    public void addParam(String key, String value) {
        params.put(key, value);
    }

    public String getParam(String key) {
        return params.get(key);
    }
}

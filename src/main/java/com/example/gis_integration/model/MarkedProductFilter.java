package com.example.gis_integration.model;

import lombok.Data;
import java.util.Map;

@Data
public class MarkedProductFilter {
    private Map<String, String> params;

    public void addParam(String key, String value) {
        if (params != null) {
            params.put(key, value);
        }
    }

    public String getParam(String key) {
        return params != null ? params.get(key) : null;
    }
}
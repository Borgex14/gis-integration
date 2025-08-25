package com.example.gis_integration.type;

public enum DocumentType {
    AGGREGATION("AGGREGATION"),
    DISAGGREGATION("DISAGGREGATION"),
    REAGGREGATION("REAGGREGATION"),
    OST_DESCRIPTION("OST_DESCRIPTION");

    private final String value;

    DocumentType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}

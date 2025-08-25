package com.example.gis_integration.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
class CrossBorderProduct {
    @JsonFormat(pattern = "yyyy-MM-dd")
    @JsonProperty("certificate_date")
    private String certificateDate;

    @JsonProperty("certificate_number")
    private String certificateNumber;

    @JsonProperty("certificate_type")
    private String certificateType;

    private Double cost;

    private String ki;
    private String kitu;

    @JsonProperty("tnved_code")
    private String tnvedCode;

    @JsonProperty("vat_value")
    private Double vatValue;
}

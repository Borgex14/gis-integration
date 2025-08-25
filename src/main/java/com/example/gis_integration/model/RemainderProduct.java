package com.example.gis_integration.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
class RemainderProduct {
    @JsonFormat(pattern = "yyyy-MM-dd")
    @JsonProperty("certificate_date")
    private String certificateDate;

    @JsonProperty("certificate_number")
    private String certificateNumber;

    @JsonProperty("certificate_type")
    private String certificateType;

    private String country;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @JsonProperty("declaration_date")
    private String declarationDate;

    @JsonProperty("declaration_number")
    private String declarationNumber;

    private String ki;
    private String kitu;
}

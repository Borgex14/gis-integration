package com.example.gis_integration.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
class ContractProduct {
    @JsonFormat(pattern = "yyyy-MM-dd")
    @JsonProperty("certificate_doc_date")
    private String certificateDocDate;

    @JsonProperty("certificate_doc_number")
    private String certificateDocNumber;

    @JsonProperty("certificate_doc_type")
    private String certificateDocType;

    @JsonProperty("productName")
    private String productName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @JsonProperty("production_date")
    private String productionDate;

    @JsonProperty("tnved_code")
    private String tnvedCode;

    private String uit;
    private String uitu;
}

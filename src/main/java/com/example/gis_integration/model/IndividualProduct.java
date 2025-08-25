package com.example.gis_integration.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
class IndividualProduct {
    @JsonProperty("productName")
    private String productName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @JsonProperty("receivingDate")
    private String receivingDate;

    private String uit;
    private String uitu;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @JsonProperty("product_receiving_date")
    private String productReceivingDate;
}

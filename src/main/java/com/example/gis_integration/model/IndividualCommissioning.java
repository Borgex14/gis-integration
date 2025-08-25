package com.example.gis_integration.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.util.List;

@Data
public class IndividualCommissioning {
    @JsonProperty("doc_type")
    private String docType;

    @JsonProperty("participant_inn")
    private String participantInn;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @JsonProperty("product_receiving_date")
    private String productReceivingDate;

    @JsonProperty("products_list")
    private List<IndividualProduct> productsList;
}


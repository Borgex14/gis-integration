package com.example.gis_integration.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class OstDescriptionDocument {
    @JsonProperty("trade_participant_inn")
    private String participantInn;

    @JsonProperty("products_list")
    private List<ProductDescription> products;
}
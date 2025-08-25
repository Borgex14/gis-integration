package com.example.gis_integration.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class AggregationDocument {
    @JsonProperty("participantId")
    private String participantInn;

    @JsonProperty("aggregationUnits")
    private List<AggregationUnit> units;

    @JsonProperty("sntins")
    private List<String> sntins;

    @JsonProperty("unitSerialNumber")
    private String unitSerialNumber;

    private String documentFormat = "MANUAL";
    private String productGroup = "shoes";
    private String type = "AGGREGATION";
    private String signature;
}
package com.example.gis_integration.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
class AggregationUnit {
    @JsonProperty("aggregationType")
    private String type = "AGGREGATION";

    @JsonProperty("aggregationUnits")
    private List<AggregationUnit> childUnits;

    @JsonProperty("sntins")
    private List<String> sntins;

    @JsonProperty("unitSerialNumber")
    private String unitSerialNumber;
}

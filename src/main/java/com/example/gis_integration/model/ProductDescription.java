package com.example.gis_integration.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ProductDescription {
    private String brand;
    private String consumerAge;
    private String model;
    private String name;
    private String productGender;
    private String releaseMethod;

    @JsonProperty("tnved_code_2")
    private String tnvedCode2;
}
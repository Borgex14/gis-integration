package com.example.gis_integration.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class MarkedProductChild {
    private String cis;
    private String gtin;
    private String tnvd;
    private String tnvedGroup;
    private String productName;
    private String ownerName;
    private String ownerInn;
    private String producerName;
    private String producerInn;
    private String status;
    private String emissionDate;
    private String lastDocId;
    private String name;
    private String brand;
    private String model;
    private String country;
    private String productTypeDesc;
    private String color;
    private String materialUpper;
    private String materialLining;
    private String packageType;
    private String productType;

    private String parentCis;
    private String packagingLevel;
    private Boolean isBaseUnit;
}
package com.example.gis_integration.model;

import com.example.gis_integration.state.ProductStatus;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class MarkedProductInfo {
    private String cis;
    private String gtin;
    private String tnvd;
    private String tnvedGroup;
    private String productName;
    private String ownerName;
    private String ownerInn;
    private String producerName;
    private String producerInn;
    private ProductStatus status;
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

    @JsonProperty("children")
    private List<MarkedProductChild> children;

    private List<RemarkInfo> remarks;

    private String introductionDate;
    private String lastOperationDate;
    private String verificationStatus;
    private String packagingType;
    private Boolean isMarked;

    public String getStatusString() {
        return status != null ? status.getCode() : null;
    }

    public String getStatusDescription() {
        return status != null ? status.getDescription() : null;
    }
}


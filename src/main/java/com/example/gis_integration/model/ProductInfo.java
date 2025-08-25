package com.example.gis_integration.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductInfo {
    private String cis;
    private String gtin;
    private String tnVedEaes;
    private String tnVedEaesGroup;
    private String productName;
    private String producerInn;
    private String producerName;
    private String emissionDate;
    private String ownerInn;
    private String ownerName;
    private String participantName;
    private String participantInn;
    private String status;
    private String lastDocId;
    private String emissionType;

    @JsonProperty("children")
    private List<ProductChild> children;

    private Integer countChildren;
    private String packType;
    private String parent;
    private String producedDate;
    private String introducedDate;
    private String expireDate;
    private String withdrawReason;
    private LocalDateTime introductionDate;
    private LocalDateTime lastOperationDate;
}


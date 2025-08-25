package com.example.gis_integration.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
class Product {
    private String code;
    private String name;
    private String description;
    private String kind;
    private String articul;
    private String viewCode;
    private String dictionaryCode;
    private String quantity;
    private String pricePerUnit;
    private String price;
    private String priceWithoutVat;
    private String exciseAmount;
    private String vatAmount;
    private String vatRate;
    private List<GoodIdentificationNumber> goodIdentificationNumbers;
    private Unit unit;
    private CustomsDeclaration customsDeclaration;
    private List<Detail> details;

    @JsonProperty("certificate_document")
    private String certificateDocument;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @JsonProperty("certificate_document_date")
    private String certificateDocumentDate;

    @JsonProperty("certificate_document_number")
    private String certificateDocumentNumber;

    @JsonProperty("owner_inn")
    private String ownerInn;

    @JsonProperty("producer_inn")
    private String producerInn;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @JsonProperty("production_date")
    private String productionDate;

    @JsonProperty("tnved_code")
    private String tnvedCode;

    @JsonProperty("uit_code")
    private String uitCode;

    @JsonProperty("uitu_code")
    private String uituCode;
}

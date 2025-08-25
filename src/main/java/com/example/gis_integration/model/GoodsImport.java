package com.example.gis_integration.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.util.List;

@Data
public class GoodsImport {
    @JsonProperty("doc_id")
    private String docId;

    @JsonProperty("doc_type")
    private String docType;

    @JsonProperty("reg_number")
    private String regNumber;

    @JsonProperty("doc_status")
    private String docStatus;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @JsonProperty("reg_date")
    private String regDate;

    @JsonProperty("participant_inn")
    private String participantInn;

    @JsonProperty("participant_name")
    private String participantName;

    @JsonProperty("declaration_date")
    private Long declarationDate;

    @JsonProperty("declaration_number")
    private String declarationNumber;

    @JsonProperty("customs_code")
    private String customsCode;

    @JsonProperty("decision_code")
    private Integer decisionCode;

    private List<ImportProduct> products;

    @JsonProperty("pdfFile")
    private String pdfFile;
}


package com.example.gis_integration.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.util.List;

@Data
public class CrossBorder {
    @JsonProperty("country_oksm")
    private String countryOksm;

    @JsonProperty("exporter_name")
    private String exporterName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @JsonProperty("import_date")
    private String importDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @JsonProperty("primary_document_date")
    private String primaryDocumentDate;

    @JsonProperty("primary_document_number")
    private String primaryDocumentNumber;

    @JsonProperty("products_list")
    private List<CrossBorderProduct> productsList;

    @JsonProperty("sender_tax_number")
    private String senderTaxNumber;

    @JsonProperty("trade_participant_inn")
    private String tradeParticipantInn;
}


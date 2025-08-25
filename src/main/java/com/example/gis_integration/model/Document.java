package com.example.gis_integration.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Document {
    private String id;
    private Integer type;
    private Integer status;
    private Content content;
    private Participant recipient;
    private String number;

    @JsonFormat(shape = JsonFormat.Shape.NUMBER)
    private Long createdAt;

    @JsonFormat(shape = JsonFormat.Shape.NUMBER)
    private Long date;

    @JsonProperty("total_price")
    private String totalPrice;

    @JsonProperty("total_vat_amount")
    private String totalVatAmount;

    @JsonProperty("total_price_without_vat")
    private String totalPriceWithoutVat;
}


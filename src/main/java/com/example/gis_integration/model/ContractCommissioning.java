package com.example.gis_integration.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.util.List;

@Data
public class ContractCommissioning {
    @JsonProperty("doc_type")
    private String docType;

    private Boolean owner;

    @JsonProperty("owner_inn")
    private String ownerInn;

    private Boolean producer;

    @JsonProperty("producer_inn")
    private String producerInn;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @JsonProperty("production_date")
    private String productionDate;

    @JsonProperty("production_order")
    private String productionOrder;

    @JsonProperty("products_list")
    private List<ContractProduct> productsList;
}


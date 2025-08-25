package com.example.gis_integration.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.util.List;

@Data
public class RemaindersMarking {
    @JsonProperty("trade_participant_inn")
    private String tradeParticipantInn;

    @JsonProperty("products_list")
    private List<RemainderProduct> productsList;
}


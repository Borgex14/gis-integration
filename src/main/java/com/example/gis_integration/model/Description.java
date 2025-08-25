package com.example.gis_integration.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
class Description {
    @JsonProperty("participantInn")
    private String participantInn;
}

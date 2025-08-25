package com.example.gis_integration.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class RemarkInfo {
    private String curr;
    private String date;
    private String prev;

    private String remarkId;
    private String remarkType;
    private String remarkDate;
    private String remarkReason;
    private String remarkDescription;
    private String remarkStatus;

    @JsonProperty("initiatorInn")
    private String initiatorInn;

    @JsonProperty("initiatorName")
    private String initiatorName;

    @JsonProperty("targetCis")
    private String targetCis;

    @JsonProperty("newCis")
    private String newCis;
}

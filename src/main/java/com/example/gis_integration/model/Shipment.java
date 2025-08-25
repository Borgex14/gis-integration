package com.example.gis_integration.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.List;

@Data
class Shipment {
    @JsonFormat(shape = JsonFormat.Shape.NUMBER)
    private Long date;
    private String carriageInfo;
    private Employee employee;
    private List<GroundsDocument> groundsDocuments;
    private Participant carrier;
    private List<Waybill> waybills;
}

package com.example.gis_integration.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

@Data
class ShipmentConfirmation {
    private String docName;
    private String docNumber;

    @JsonFormat(shape = JsonFormat.Shape.NUMBER)
    private Long docDate;
}

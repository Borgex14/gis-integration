package com.example.gis_integration.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

@Data
class GroundsDocument {
    private String title;
    private String number;

    @JsonFormat(shape = JsonFormat.Shape.NUMBER)
    private Long date;
    private String details;
    private String id;
}

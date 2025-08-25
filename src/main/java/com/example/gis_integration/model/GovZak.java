package com.example.gis_integration.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

@Data
class GovZak {
    @JsonFormat(shape = JsonFormat.Shape.NUMBER)
    private Long date;
    private String number;
    private String sellerAccount;
    private String sellerCode;
    private String sellerTargetCode;
    private String sellerFederalCode;
    private String sellerFederalName;
}

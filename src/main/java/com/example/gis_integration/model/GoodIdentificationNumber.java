package com.example.gis_integration.model;

import lombok.Data;

import java.util.List;

@Data
class GoodIdentificationNumber {
    private String id;
    private List<String> cis;
    private List<String> packNum;
}

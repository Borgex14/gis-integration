package com.example.gis_integration.model;

import lombok.Data;

import java.util.List;

@Data
public class ProductChild {
    private String cis;
    private String brand;
    private List<String> children;
    private String packageType;
    private String status;
    private String statusEx;
}

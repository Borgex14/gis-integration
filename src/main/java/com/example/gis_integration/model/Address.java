package com.example.gis_integration.model;

import lombok.Data;

@Data
class Address {
    private Region region;
    private String postalCode;
    private String district;
    private String city;
    private String locality;
    private String street;
    private String plot;
    private String building;
    private String office;
}

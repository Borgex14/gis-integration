package com.example.gis_integration.model;

import lombok.Data;

@Data
class Signer {
    private Integer authority;
    private Integer status;
    private String grounds;
    private String organizationGrounds;
    private String name;
    private String surname;
    private String patronymic;
    private String inn;
    private String details;
}

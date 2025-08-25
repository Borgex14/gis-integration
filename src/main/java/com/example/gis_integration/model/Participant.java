package com.example.gis_integration.model;

import lombok.Data;

@Data
class Participant {
    private Integer id;
    private String extraId;
    private String inn;
    private String kpp;
    private String name;
    private String surname;
    private String patronymic;
    private String certificateDetails;
    private String details;
    private Address address;
}

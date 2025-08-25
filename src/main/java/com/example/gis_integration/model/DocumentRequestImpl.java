package com.example.gis_integration.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@EqualsAndHashCode(callSuper = true)
@Data
public class DocumentRequestImpl extends DocumentRequest {
    private String documentFormat;
    private String productGroup;
    private String type;
    @Getter
    @Setter
    private Object documentData;

    @Override
    public String getDocumentFormat() {
        return documentFormat;
    }

    @Override
    public String getProductGroup() {
        return productGroup;
    }

    @Override
    public String getType() {
        return type;
    }

}
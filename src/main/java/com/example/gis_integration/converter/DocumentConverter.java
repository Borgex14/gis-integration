package com.example.gis_integration.converter;

import com.example.gis_integration.exception.DocumentProcessingException;
import com.example.gis_integration.model.DocumentRequest;
import com.example.gis_integration.model.OstDescriptionDocument;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

@Component
public class DocumentConverter {
    public String toJson(DocumentRequest document) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.writeValueAsString(document);
        } catch (JsonProcessingException e) {
            throw new DocumentProcessingException("Failed to convert document to JSON", e);
        }
    }

    public String toCsv(OstDescriptionDocument document) {
        StringBuilder csv = new StringBuilder();
        csv.append("ИНН участника оборота,Версия\n");
        csv.append(document.getParticipantInn()).append(",2\n");
        csv.append("Список товаров,,,,,,\n");
        csv.append("Код товарной номенклатуры (2 знака),Торговая Марка Бренд,Наименование товара,Целевой пол,Способ ввода товара в оборот,Возраст потребителя,Модель / артикул производителя\n");

        document.getProducts().forEach(product -> {
            csv.append(product.getTnvedCode2()).append(",")
                    .append(escapeCsv(product.getBrand())).append(",")
                    .append(escapeCsv(product.getName())).append(",")
                    .append(escapeCsv(product.getProductGender())).append(",")
                    .append(escapeCsv(product.getReleaseMethod())).append(",")
                    .append(escapeCsv(product.getConsumerAge())).append(",")
                    .append(escapeCsv(product.getModel())).append("\n");
        });

        return csv.toString();
    }

    private String escapeCsv(String value) {
        if (value == null) return "";
        return value.contains(",") ? "\"" + value + "\"" : value;
    }
}

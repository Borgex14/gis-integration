package com.example.gis_integration.validator;

import com.example.gis_integration.exception.DocumentValidationException;
import com.example.gis_integration.model.OstDescriptionDocument;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DocumentValidator {
    public void validateOstDescription(OstDescriptionDocument document) {
        List<String> errors = new ArrayList<>();

        if (document.getParticipantInn() == null || !document.getParticipantInn().matches("\\d{10}|\\d{12}")) {
            errors.add("Invalid participant INN");
        }

        if (document.getProducts() == null || document.getProducts().isEmpty()) {
            errors.add("Products list cannot be empty");
        } else {
            document.getProducts().forEach(product -> {
                if (product.getTnvedCode2() == null || !product.getTnvedCode2().matches("\\d{2}")) {
                    errors.add("Invalid TNVED code");
                }
            });
        }

        if (!errors.isEmpty()) {
            throw new DocumentValidationException("Document validation failed", errors);
        }
    }
}
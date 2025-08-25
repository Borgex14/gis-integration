package com.example.gis_integration.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.List;

@Data
class Content {
    private String number;

    @JsonFormat(shape = JsonFormat.Shape.NUMBER)
    private Long date;

    private String govContractId;
    private String totalPrice;
    private String totalVatAmount;
    private String totalPriceWithoutVat;
    private Revision revision;
    private Author author;
    private Participant seller;
    private Participant buyer;
    private Participant consignor;
    private Participant consignee;
    private Participant svFactor;
    private GovZak gosZak;
    private MoneyGrounds moneyGrounds;
    private List<PaymentDocument> paymentDocuments;
    private Currency currency;
    private List<Product> products;
    private Shipment shipment;
    private Signer signer;
    private List<ShipmentConfirmation> shipmentConfirmation;
}

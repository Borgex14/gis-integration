package com.example.gis_integration.controller;

import com.example.gis_integration.api.IdentifyToolsApi;
import com.example.gis_integration.api.MarkedProductsApi;
import com.example.gis_integration.model.MarkedProductInfo;
import com.example.gis_integration.model.ProductFilter;
import com.example.gis_integration.model.ProductInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final IdentifyToolsApi identifyToolsApi;
    private final MarkedProductsApi markedProductsApi;

    @GetMapping("/{cis}")
    public ProductInfo getProductInfo(@PathVariable String cis) {
        return identifyToolsApi.getProductInfoByCis(cis);
    }

    @GetMapping
    public List<ProductInfo> getProducts(ProductFilter filter) {
        return identifyToolsApi.getProductsByFilter(filter);
    }

    @GetMapping("/marked/{cis}")
    public MarkedProductInfo getMarkedProductInfo(@PathVariable String cis) {
        return markedProductsApi.getMarkedProductInfo(cis);
    }
}

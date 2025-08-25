package com.example.gis_integration.model;

import lombok.Data;
import java.util.List;

@Data
public class ProductListResponse {
    private List<ProductInfo> results;
    private Integer totalCount;
    private Integer page;
    private Integer pageSize;

    public List<ProductInfo> getResults() {
        return results;
    }

    public void setResults(List<ProductInfo> results) {
        this.results = results;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }

    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }
}
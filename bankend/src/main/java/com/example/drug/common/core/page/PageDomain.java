package com.example.drug.common.core.page;

import lombok.Data;

@Data
public class PageDomain {
    private Integer pageNum;
    private Integer pageSize;
    private String orderByColumn;
    private String isAsc = "asc";

    public String getOrderBy() {
        if (orderByColumn == null || orderByColumn.trim().equals("")) {
            return "";
        }
        return orderByColumn + " " + isAsc;
    }

    public void setIsAsc(String isAsc) {
        this.isAsc = "ascending".equals(isAsc) ? "asc" : "desc";
    }
}
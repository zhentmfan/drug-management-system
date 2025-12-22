package com.example.drug.domain;

import lombok.Data;

@Data
public class DrugQueryParam {
    Long catId;
    String name;
    String manufacturer;
    String descp;
    Double price1;
    Double price2;
    Integer stockMin;
    Integer stockMax;

    public void setName(String name) {
        this.name = name;
        if ("".equals(this.name)) {
            this.name = null;
        }
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
        if ("".equals(this.manufacturer)) {
            this.manufacturer = null;
        }
    }

    public void setDescp(String descp) {
        this.descp = descp;
        if ("".equals(this.descp)) {
            this.descp = null;
        }
    }
}
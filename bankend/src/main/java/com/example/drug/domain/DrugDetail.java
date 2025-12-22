package com.example.drug.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.util.Date;

@Data
public class DrugDetail {
    Long id;
    String name;
    String descp;
    String photoUrl;
    String manufacturer;
    Double price;
    Integer stock;
    String specification;
    String usageMethod;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    Date productionDate;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    Date expireDate;
    Long catId;
    String categoryName;
}
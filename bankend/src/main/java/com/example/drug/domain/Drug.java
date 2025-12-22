package com.example.drug.domain;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import java.util.Date;

@Data
public class Drug {
    Long id;
    String name;
    String descp;
    String photoUrl;
    String manufacturer;  // 生产厂家
    Double price;
    Integer stock;       // 库存
    String specification; // 规格
    String usageMethod;  // 用法用量
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    Date productionDate; // 生产日期
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    Date expireDate;     // 有效期至
    Long catId;          // 分类ID
}
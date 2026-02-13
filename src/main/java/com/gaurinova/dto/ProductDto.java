package com.gaurinova.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ProductDto
{
    private Integer productId;
    private String productName;
    private String productDesc;
    private String productTitle;
    private Integer unitPrice;
    private String imageUrl;
    private Boolean activeSwitch;
    private Integer unitsStock;
    private Integer createdBy;
    private Integer updatedBy;
    private LocalDate createdDate;
    private LocalDate lastUpdated;
}
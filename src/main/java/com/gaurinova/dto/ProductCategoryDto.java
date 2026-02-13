package com.gaurinova.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ProductCategoryDto
{
    private Integer categoryId;
    private String categoryName;
    private String activeSwitch;
    private Integer createdBy;
    private Integer updatedBy;
    private LocalDate createdDate;
    private LocalDate lastUpdated;
}
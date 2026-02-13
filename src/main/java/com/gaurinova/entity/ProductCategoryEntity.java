package com.gaurinova.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDate;

@Entity
@Setter
@Getter
@Table(name = "PRODUCT_CATEGORY")
public class ProductCategoryEntity
{
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer categoryId;

    private String categoryName;

    private String activeSwitch;

    private Integer createdBy;
    private Integer updatedBy;

    @CreatedDate
    private LocalDate createdDate;

    @LastModifiedDate
    private LocalDate lastUpdated;
}
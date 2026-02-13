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
@Table(name = "PRODUCT")
public class ProductEntity
{
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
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

        @CreatedDate
		private LocalDate createdDate;

        @LastModifiedDate
		private LocalDate lastUpdated;

    @ManyToOne
    @JoinColumn(name= "category_id")
		private ProductCategoryEntity category;
}
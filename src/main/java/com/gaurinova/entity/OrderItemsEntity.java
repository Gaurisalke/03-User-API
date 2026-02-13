package com.gaurinova.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
@Table(name = "ORDER_ITEMS")
public class OrderItemsEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer orderItemId;

    private String imageUrl;
    private Integer unitPrice;
    private Integer quantity;

    @ManyToOne
    @JoinColumn(name= "product_id")
    private ProductEntity product;

    @ManyToOne
    @JoinColumn(name= "order_id")
    private OrderEntity orderId;
}
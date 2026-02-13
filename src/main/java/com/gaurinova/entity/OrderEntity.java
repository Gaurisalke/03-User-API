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
@Table(name = "ORDERS")
public class OrderEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer orderId;

    private String orderTrackingNum;

    private Integer totalQuantity;

    private Integer totalPrice;

    private String orderStatus;    // PENDING, SHIPPED, DELIVERED

    private LocalDate deliveryDate;

    private String paymentStatus;

    private String razorpayOrderId;

    private String razorpayPaymentId;

    @CreatedDate
    private LocalDate createdDate;

    @LastModifiedDate
    private LocalDate updatedDate;

    @ManyToOne
    @JoinColumn(name = "USER_ID")
    private UserEntity user;

    @ManyToOne
    @JoinColumn(name = "ADDR_ID")
    private ShippingAddressEntity shippingAddress;
}
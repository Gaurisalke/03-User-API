package com.gaurinova.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class OrderDto
{
    private Integer orderId;
    private String orderTrackingNum;
    private Integer totalQuantity;
    private Integer totalPrice;
    private String orderStatus;   // PENDING, SHIPPED, DELIVERED
    private LocalDate deliveryDate;
    private String paymentStatus;
    private String razorpayOrderId;
    private String razorpayPaymentId;
    private LocalDate createdDate;
    private LocalDate updatedDate;
}

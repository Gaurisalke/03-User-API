package com.gaurinova.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
@Table(name = "SHIPPING_ADDRESS")
public class ShippingAddressEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer addressId;

    private String houseNum;

    private String city;

    private String state;

    private String zipcode;

    private String country;

    // Permanant or Temporary
    private String addressType;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;
}
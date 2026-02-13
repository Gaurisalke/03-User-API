package com.gaurinova.dto;

import lombok.Data;

@Data
public class ShippingAddressDto
{
    private Integer addressId;
    private String houseNum;
    private String city;
    private String state;
    private String zipcode;
    private String country;
    private String addressType;
}
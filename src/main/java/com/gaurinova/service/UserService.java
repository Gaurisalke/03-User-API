package com.gaurinova.service;

import com.gaurinova.dto.ResetPwdDto;
import com.gaurinova.dto.ShippingAddressDto;
import com.gaurinova.dto.UserDto;

public interface UserService
{
    public UserDto saveUser(UserDto userDto);
    public UserDto loginUser(String email, String password);
    public UserDto getUserByEmail(String email);
    public ResetPwdDto resetPassword(ResetPwdDto resetPwdDto);
    public ShippingAddressDto saveShippingAddress(ShippingAddressDto shippingAddressDto);
    public ShippingAddressDto deleteShippingAddress(Integer shippingAddressId);
}

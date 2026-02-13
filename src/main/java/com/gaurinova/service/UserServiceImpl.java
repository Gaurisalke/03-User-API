package com.gaurinova.service;

import com.gaurinova.dto.ResetPwdDto;
import com.gaurinova.dto.ShippingAddressDto;
import com.gaurinova.dto.UserDto;
import com.gaurinova.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService
{
    @Autowired
    private UserRepo ur;

    @Override
    public UserDto saveUser(UserDto userDto)
    {
        return null;
    }

    @Override
    public UserDto loginUser(String email, String password) {
        return null;
    }

    @Override
    public UserDto getUserByEmail(String email) {
        return null;
    }

    @Override
    public ResetPwdDto resetPassword(ResetPwdDto resetPwdDto) {
        return null;
    }

    @Override
    public ShippingAddressDto saveShippingAddress(ShippingAddressDto shippingAddressDto) {
        return null;
    }

    @Override
    public ShippingAddressDto deleteShippingAddress(Integer shippingAddressId) {
        return null;
    }
}

package com.gaurinova.repo;

import com.gaurinova.entity.ShippingAddressEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShippingAddressRepo extends JpaRepository<ShippingAddressEntity,Integer> {
}

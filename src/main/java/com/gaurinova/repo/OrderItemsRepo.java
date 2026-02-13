package com.gaurinova.repo;

import com.gaurinova.entity.OrderItemsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemsRepo extends JpaRepository<OrderItemsEntity, Integer> {
}

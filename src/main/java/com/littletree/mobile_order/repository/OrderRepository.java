package com.littletree.mobile_order.repository;

import com.littletree.mobile_order.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}

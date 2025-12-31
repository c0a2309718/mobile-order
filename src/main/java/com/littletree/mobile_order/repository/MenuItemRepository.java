package com.littletree.mobile_order.repository;

import com.littletree.mobile_order.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
}

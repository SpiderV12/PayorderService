package com.ultrastore.Payandinventory.Repository;

import com.ultrastore.Payandinventory.Model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderItemRep extends JpaRepository<OrderItem, Integer> {
}

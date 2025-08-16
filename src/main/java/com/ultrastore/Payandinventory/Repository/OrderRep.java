package com.ultrastore.Payandinventory.Repository;

import com.ultrastore.Payandinventory.Model.Order;
import com.ultrastore.Payandinventory.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRep extends JpaRepository<Order, Integer> {
}

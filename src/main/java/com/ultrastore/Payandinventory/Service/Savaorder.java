package com.ultrastore.Payandinventory.Service;

import com.ultrastore.Payandinventory.DTO.Comingorder;
import com.ultrastore.Payandinventory.Model.Order;
import com.ultrastore.Payandinventory.Model.OrderItem;
import com.ultrastore.Payandinventory.Model.Product;
import com.ultrastore.Payandinventory.Model.User;
import com.ultrastore.Payandinventory.Repository.OrderItemRep;
import com.ultrastore.Payandinventory.Repository.OrderRep;
import com.ultrastore.Payandinventory.Repository.ProudctReop;
import com.ultrastore.Payandinventory.Repository.UserReop;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class Savaorder {
    @Autowired
    private UserReop userReop;

    @Autowired
    private ProudctReop proudctReop;

    @Autowired
    private OrderRep orderRep;

    @Autowired
    private OrderItemRep orderItemRep;

    public String saveOrder(Comingorder comingorder) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            var userOptional = userReop.findById(authentication.getName());

            if (userOptional.isEmpty()) {
                return "User not found";
            }
            User user = userOptional.get();

            Order order = new Order();
            order.setIdOrder(comingorder.getIdorder());
            order.setUser(user);

            Map<Integer, Integer> productCountMap = new HashMap<>();
            for (int productId : comingorder.idsproducts) {
                productCountMap.put(productId, productCountMap.getOrDefault(productId, 0) + 1);
            }

            List<OrderItem> orderItems = new ArrayList<>();

            for (Map.Entry<Integer, Integer> entry : productCountMap.entrySet()) {
                int productId = entry.getKey();
                int quantity = entry.getValue();

                var productOptional = proudctReop.findById(productId);
                if (productOptional.isEmpty()) {
                    return "Product with ID " + productId + " not found";
                }
                Product product = productOptional.get();

                int currentCount = product.getCount();
                int newCount = currentCount - quantity;
                if (newCount < 0) {
                    return "Not enough stock for product ID " + productId;
                }
                product.setCount(newCount);
                proudctReop.save(product);

                OrderItem orderItem = new OrderItem();
                orderItem.setOrder(order);
                orderItem.setProduct(product);

                orderItems.add(orderItem);
            }

            order.setOrderItems(orderItems);
            orderRep.save(order);

            return "Order saved successfully with ID: " + order.getIdOrder();

        } catch (Exception e) {
            return "Error saving order: " + e.getMessage();
        }
    }

}

package com.canteen.app.repository;

import com.canteen.app.model.Order;
import com.canteen.app.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    // Get all items for a specific order
    List<OrderItem> findByOrder(Order order);
}
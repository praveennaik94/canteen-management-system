package com.canteen.app.service;

import com.canteen.app.dto.*;
import com.canteen.app.model.*;
import com.canteen.app.repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final UserRepository userRepository;
    private final CollegeRepository collegeRepository;
    private final MenuItemRepository menuItemRepository;

    // ✅ 1. Place order
    @Transactional
    public OrderResponse placeOrder(String email, OrderRequest request) {

        User student = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        College college = collegeRepository.findById(request.getCollegeId())
                .orElseThrow(() -> new RuntimeException("College not found"));

        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new RuntimeException("Order must have at least one item");
        }

        Order order = Order.builder()
                .student(student)
                .college(college)
                .status("PLACED")
                .totalAmount(0.0)
                .build();

        List<OrderItem> orderItems = new ArrayList<>();
        double totalAmount = 0.0;

        for (OrderItemRequest itemReq : request.getItems()) {

            MenuItem menuItem = menuItemRepository.findById(itemReq.getMenuItemId())
                    .orElseThrow(() -> new RuntimeException(
                            "Menu item not found: " + itemReq.getMenuItemId()));

            // ✅ Check availability
            if (!menuItem.getAvailable()) {
                throw new RuntimeException(menuItem.getName() + " is not available");
            }

            // ✅ Check stock
            int qty = itemReq.getQuantity() != null ? itemReq.getQuantity() : 1;
            if (menuItem.getAvailableQuantity() < qty) {
                throw new RuntimeException(
                        "Insufficient stock for: " + menuItem.getName());
            }

            // ✅ Calculate total
            double price = menuItem.getPrice();
            totalAmount += price * qty;

            // ✅ Reduce stock
            menuItem.setAvailableQuantity(menuItem.getAvailableQuantity() - qty);
            menuItemRepository.save(menuItem);

            // ✅ Create order item
            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .menuItem(menuItem)
                    .quantity(qty)
                    .priceAtTime(price)
                    .build();

            orderItems.add(orderItem);
        }

        order.setTotalAmount(totalAmount);
        order.setItems(orderItems);

        Order savedOrder = orderRepository.save(order);
        return mapToOrderResponse(savedOrder);
    }

    // ✅ 2. Get my orders (student)
    public List<OrderResponse> getMyOrders(String email) {
        User student = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return orderRepository.findByStudent(student)
                .stream()
                .map(this::mapToOrderResponse)
                .collect(Collectors.toList());
    }

    // ✅ 3. Get orders for college (college admin)
    public List<OrderResponse> getOrdersForCollege(Long collegeId) {
        College college = collegeRepository.findById(collegeId)
                .orElseThrow(() -> new RuntimeException("College not found"));
        return orderRepository.findByCollegeWithItems(college)
                .stream()
                .map(this::mapToOrderResponse)
                .collect(Collectors.toList());
    }

    // ✅ 4. Update order status (college admin)
    @Transactional
    public OrderResponse updateOrderStatus(Long orderId, OrderStatusRequest request) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(request.getStatus());
        return mapToOrderResponse(orderRepository.save(order));
    }

    // ✅ 5. Get order by ID
    public OrderResponse getOrderById(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        return mapToOrderResponse(order);
    }

    // ✅ Map Order to OrderResponse
    private OrderResponse mapToOrderResponse(Order order) {
        List<OrderItemResponse> itemResponses = order.getItems()
                .stream()
                .map(item -> OrderItemResponse.builder()
                        .id(item.getId())
                        .menuItemId(item.getMenuItem().getId())
                        .menuItemName(item.getMenuItem().getName())
                        .quantity(item.getQuantity())
                        .priceAtTime(item.getPriceAtTime())
                        .subTotal(item.getPriceAtTime() * item.getQuantity())
                        .build())
                .collect(Collectors.toList());

        return OrderResponse.builder()
                .id(order.getId())
                .studentId(order.getStudent().getId())
                .studentName(order.getStudent().getName())
                .collegeId(order.getCollege().getId())
                .collegeName(order.getCollege().getName())
                .status(order.getStatus())
                .totalAmount(order.getTotalAmount())
                .items(itemResponses)
                .createdAt(order.getCreatedAt())
                .build();
    }
}
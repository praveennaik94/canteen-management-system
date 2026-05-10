package com.canteen.app.controller;

import com.canteen.app.dto.OrderRequest;
import com.canteen.app.dto.OrderResponse;
import com.canteen.app.dto.OrderStatusRequest;
import com.canteen.app.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // ✅ POST /api/orders — student places order
    @PostMapping
    public ResponseEntity<OrderResponse> placeOrder(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestBody OrderRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(orderService.placeOrder(userDetails.getUsername(), request));
    }

    // ✅ GET /api/orders/my — student views own orders
    @GetMapping("/my")
    public ResponseEntity<List<OrderResponse>> getMyOrders(
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(
                orderService.getMyOrders(userDetails.getUsername()));
    }

    // ✅ GET /api/orders/{orderId} — get single order
    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponse> getOrderById(
            @PathVariable Long orderId) {
        return ResponseEntity.ok(orderService.getOrderById(orderId));
    }

    // ✅ GET /api/orders/college/{collegeId} — college admin views orders
    @GetMapping("/college/{collegeId}")
    public ResponseEntity<List<OrderResponse>> getOrdersForCollege(
            @PathVariable Long collegeId) {
        return ResponseEntity.ok(
                orderService.getOrdersForCollege(collegeId));
    }

    // ✅ PATCH /api/orders/{orderId}/status — college admin updates status
    @PatchMapping("/{orderId}/status")
    public ResponseEntity<OrderResponse> updateOrderStatus(
            @PathVariable Long orderId,
            @RequestBody OrderStatusRequest request) {
        return ResponseEntity.ok(
                orderService.updateOrderStatus(orderId, request));
    }
}
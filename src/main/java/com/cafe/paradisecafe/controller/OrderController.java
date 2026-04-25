package com.cafe.paradisecafe.controller;

import com.cafe.paradisecafe.entity.Order;
import com.cafe.paradisecafe.repository.OrderRepository;
import com.cafe.paradisecafe.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class OrderController {
    private final OrderService orderService;
    private final OrderRepository orderRepository; // THIS LINE FIXES IT

    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        return orderService.saveOrder(order);
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/user/{userId}")
    public List<Order> getUserOrders(@PathVariable Long userId) {
        return orderService.getOrdersByUserId(userId);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Order> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        Order updated = orderService.updateOrderStatus(id, body.get("status"));
        return ResponseEntity.ok(updated);
    }



    @GetMapping("/stats/today")
    public Map<String, Object> getTodayStats() {
        LocalDateTime startOfDay = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0);
        List<Order> todayOrders = orderRepository.findByOrderTimeAfterOrderByOrderTimeDesc(startOfDay);

        double revenue = todayOrders.stream().mapToDouble(Order::getTotalAmount).sum();

        Map<String, Long> statusCounts = todayOrders.stream()
                .collect(Collectors.groupingBy(Order::getStatus, Collectors.counting()));

        return Map.of(
                "totalOrders", todayOrders.size(),
                "revenue", revenue,
                "statusCounts", statusCounts
        );
    }
}
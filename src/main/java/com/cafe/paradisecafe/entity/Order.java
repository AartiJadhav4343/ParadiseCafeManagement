package com.cafe.paradisecafe.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "orders")
@Data
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId; // ADD THIS - to link order to user
    private String customerName;
    private String customerPhone;
    private String type; // ADD THIS - DINE_IN or TAKEAWAY
    private String note; // ADD THIS - special instructions

    private Double totalAmount; // keep this name, or rename to 'total'
    private LocalDateTime orderTime = LocalDateTime.now();
    private String status = "PENDING"; // PENDING, PREPARING, READY, COMPLETED, CANCELLED

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "order_id")
    private List<OrderItem> items;
}
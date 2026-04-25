package com.cafe.paradisecafe.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long menuItemId;
    private String name;
    private String emoji;   // needed by frontend to display item emoji
    private Integer quantity;
    private Double price;
}

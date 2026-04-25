package com.cafe.paradisecafe.entity;
import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;


@Entity
@Table(name = "menu_items")
@Data
public class MenuItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String emoji;           // ADD THIS
    private Double price;
    private String category;        // Coffee, Snacks, Main Course
    private String description;     // ADD THIS - was missing
    private String imageUrl;

    @JsonProperty("available")
    @Column(name = "available")
    private Boolean available = true;
}
package com.cafe.paradisecafe.repository;

import com.cafe.paradisecafe.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.time.LocalDateTime;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findAllByOrderByOrderTimeDesc();

    List<Order> findByUserIdOrderByOrderTimeDesc(Long userId);

    // ADD THIS - for today's orders
    List<Order> findByOrderTimeAfterOrderByOrderTimeDesc(LocalDateTime orderTime);
}
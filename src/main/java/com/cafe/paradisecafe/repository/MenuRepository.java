package com.cafe.paradisecafe.repository;

import com.cafe.paradisecafe.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuRepository extends JpaRepository<MenuItem, Long> {

}

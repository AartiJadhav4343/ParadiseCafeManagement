package com.cafe.paradisecafe.service;

import com.cafe.paradisecafe.entity.MenuItem;
import com.cafe.paradisecafe.repository.MenuRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuService {


    private final MenuRepository menuRepository;

    public List<MenuItem> getAllMenuItems() {
        return menuRepository.findAll();
    }
}

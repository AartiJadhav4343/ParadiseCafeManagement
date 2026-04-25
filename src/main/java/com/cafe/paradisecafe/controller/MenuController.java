package com.cafe.paradisecafe.controller;

import com.cafe.paradisecafe.entity.MenuItem;
import com.cafe.paradisecafe.repository.MenuRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/menu")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class MenuController {

    private final MenuRepository menuRepo;

    @GetMapping
    public List<MenuItem> getMenu() {
        return menuRepo.findAll();
    }

    @PostMapping
    public MenuItem addItem(@RequestBody MenuItem item) {
        return menuRepo.save(item);
    }

    @PutMapping("/{id}")
    public MenuItem updateItem(@PathVariable Long id, @RequestBody MenuItem item) {
        item.setId(id);
        return menuRepo.save(item);
    }

    @PutMapping("/{id}/available")
    public MenuItem toggleAvailable(@PathVariable Long id, @RequestBody Map<String, Boolean> body) {
        MenuItem item = menuRepo.findById(id).orElseThrow();
        item.setAvailable(body.get("available")); // Changed this line
        return menuRepo.save(item);
    }

    @DeleteMapping("/{id}")
    public void deleteItem(@PathVariable Long id) {
        menuRepo.deleteById(id);
    }


}
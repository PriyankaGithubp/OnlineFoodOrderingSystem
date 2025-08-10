package com.EY.OnlineFoodOrdering_System.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.EY.OnlineFoodOrdering_System.pojo.MenuItem;
import com.EY.OnlineFoodOrdering_System.service.MenuItemService;

import java.util.List;

@RestController
@RequestMapping("/api/menu")
public class MenuController {
    private final MenuItemService service;
    public MenuController(MenuItemService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<MenuItem> add(@RequestBody MenuItem item) {
        return ResponseEntity.ok(service.create(item));
    }

    @GetMapping
    public ResponseEntity<List<MenuItem>> list() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MenuItem> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }
}


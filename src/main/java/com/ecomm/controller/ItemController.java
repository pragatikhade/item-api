package com.ecomm.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ecomm.model.Item;
import com.ecomm.service.ItemService;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    // Add new item
    @PostMapping
    public ResponseEntity<?> addItem(@RequestBody Item item) {

        if (item.getId() == null ||
                item.getName() == null || item.getName().isBlank()) {

            return ResponseEntity.badRequest()
                    .body("Id and name are required fields.");
        }

        return ResponseEntity.ok(itemService.addItem(item));
    }

    // Get item by id
    @GetMapping("/{id}")
    public ResponseEntity<?> getItemById(@PathVariable Long id) {

        Item item = itemService.getItemById(id);

        if (item == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(item);
    }
}

package com.anycomp.marketplace.controller;

import com.anycomp.marketplace.dto.ItemDTO;
import com.anycomp.marketplace.entity.Item;
import com.anycomp.marketplace.service.ItemService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
public class ItemController {
    private final ItemService service;
    public ItemController(ItemService service) { this.service = service; }

    @GetMapping("/items")
    public Page<Item> list(Pageable pageable) { return service.findAll(pageable); }

    @GetMapping("/items/{id}")
    public Item get(@PathVariable Long id) { return service.findById(id); }

    @GetMapping("/sellers/{sellerId}/items")
    public Page<Item> bySeller(@PathVariable Long sellerId, Pageable pageable) { return service.findBySeller(sellerId, pageable); }

    @PostMapping("/sellers/{sellerId}/items")
    public Item add(@PathVariable Long sellerId, @Valid @RequestBody ItemDTO dto) { return service.addToSeller(sellerId, dto); }

    @PutMapping("/items/{id}")
    public Item update(@PathVariable Long id, @RequestBody ItemDTO dto) { return service.update(id, dto); }

    @DeleteMapping("/items/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}

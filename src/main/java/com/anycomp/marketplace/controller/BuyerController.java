package com.anycomp.marketplace.controller;

import com.anycomp.marketplace.entity.Buyer;
import com.anycomp.marketplace.service.BuyerService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

@RestController
@RequestMapping("/buyers")
public class BuyerController {
    private final BuyerService service;
    public BuyerController(BuyerService service) { this.service = service; }

    @GetMapping
    public Page<Buyer> list(Pageable pageable) { return service.findAll(pageable); }

    @GetMapping("/{id}")
    public Buyer get(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    public Buyer create(@Valid @RequestBody Buyer b) { return service.create(b); }

    @PutMapping("/{id}")
    public Buyer update(@PathVariable Long id, @Valid @RequestBody Buyer b) { return service.update(id, b); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
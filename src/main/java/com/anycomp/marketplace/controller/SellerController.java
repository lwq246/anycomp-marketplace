package com.anycomp.marketplace.controller;


import com.anycomp.marketplace.entity.Seller;
import com.anycomp.marketplace.service.SellerService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sellers")
public class SellerController {
    private final SellerService service;
    public SellerController(SellerService service) { this.service = service; }

    @GetMapping
    public Page<Seller> list(Pageable pageable) { return service.findAll(pageable); }

    @GetMapping("/{id}")
    public Seller get(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    public Seller create(@Valid @RequestBody Seller s) { return service.create(s); }

    @PutMapping("/{id}")
    public Seller update(@PathVariable Long id, @Valid @RequestBody Seller s) { return service.update(id, s); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}

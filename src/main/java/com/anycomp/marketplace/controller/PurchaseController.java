package com.anycomp.marketplace.controller;


import com.anycomp.marketplace.dto.PurchaseRequest;
import com.anycomp.marketplace.entity.Purchase;
import com.anycomp.marketplace.service.PurchaseService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
public class PurchaseController {
    private final PurchaseService service;
    public PurchaseController(PurchaseService service) { this.service = service; }

    @PostMapping("/purchase")
    public Purchase purchase(@Valid @RequestBody PurchaseRequest req) {
        return service.purchase(req);
    }
}

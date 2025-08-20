package com.anycomp.marketplace.service;

import com.anycomp.marketplace.dto.PurchaseRequest;
import com.anycomp.marketplace.entity.*;
import com.anycomp.marketplace.exception.InsufficientStockException;
import com.anycomp.marketplace.exception.NotFoundException;
import com.anycomp.marketplace.repository.BuyerRepository;
import com.anycomp.marketplace.repository.ItemRepository;
import com.anycomp.marketplace.repository.PurchaseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PurchaseService {
    private final BuyerRepository buyerRepo;
    private final ItemRepository itemRepo;
    private final PurchaseRepository purchaseRepo;

    public PurchaseService(BuyerRepository buyerRepo, ItemRepository itemRepo, PurchaseRepository purchaseRepo) {
        this.buyerRepo = buyerRepo; this.itemRepo = itemRepo; this.purchaseRepo = purchaseRepo;
    }

    @Transactional
    public Purchase purchase(PurchaseRequest req) {
        Buyer buyer = buyerRepo.findById(req.getBuyerId())
                .orElseThrow(() -> new NotFoundException("Buyer not found: " + req.getBuyerId()));
        Item item = itemRepo.findById(req.getItemId())
                .orElseThrow(() -> new NotFoundException("Item not found: " + req.getItemId()));

        if (item.getQuantity() == null || item.getQuantity() < req.getQuantity()) {
            throw new InsufficientStockException("Not enough stock for item " + item.getId());
        }

        item.setQuantity(item.getQuantity() - req.getQuantity());
        itemRepo.save(item);

        double priceAtPurchase = item.getPrice();
        Purchase purchase = new Purchase(buyer, item, req.getQuantity(), req.getQuantity() * priceAtPurchase);
        return purchaseRepo.save(purchase);
    }
}

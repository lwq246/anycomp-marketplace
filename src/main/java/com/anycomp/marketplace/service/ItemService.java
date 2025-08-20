package com.anycomp.marketplace.service;

import com.anycomp.marketplace.dto.ItemDTO;
import com.anycomp.marketplace.entity.Item;
import com.anycomp.marketplace.entity.Seller;
import com.anycomp.marketplace.exception.NotFoundException;
import com.anycomp.marketplace.repository.ItemRepository;
import com.anycomp.marketplace.repository.SellerRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ItemService {
    private final ItemRepository itemRepo;
    private final SellerRepository sellerRepo;
    public ItemService(ItemRepository itemRepo, SellerRepository sellerRepo) {
        this.itemRepo = itemRepo; this.sellerRepo = sellerRepo;
    }

    public Page<Item> findAll(Pageable pageable) {
        return itemRepo.findAll(pageable);
    }
    public Item findById(Long id) {
        return itemRepo.findById(id).orElseThrow(() -> new NotFoundException("Item not found: " + id));
    }
    public Page<Item> findBySeller(Long sellerId, Pageable pageable) {
        return itemRepo.findBySellerId(sellerId, pageable);
    }
    public Item addToSeller(Long sellerId, ItemDTO dto) {
        Seller seller = sellerRepo.findById(sellerId).orElseThrow(() -> new NotFoundException("Seller not found: " + sellerId));
        Item item = new Item(dto.getName(), dto.getDescription(), dto.getPrice(), dto.getQuantity(), seller);
        return itemRepo.save(item);
    }
    public Item update(Long id, ItemDTO dto) {
        Item item = findById(id);
        if (dto.getName() != null) item.setName(dto.getName());
        if (dto.getDescription() != null) item.setDescription(dto.getDescription());
        if (dto.getPrice() != null) item.setPrice(dto.getPrice());
        if (dto.getQuantity() != null) item.setQuantity(dto.getQuantity());
        return itemRepo.save(item);
    }
    public void delete(Long id) { itemRepo.deleteById(id); }
}


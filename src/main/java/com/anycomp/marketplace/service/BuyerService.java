package com.anycomp.marketplace.service;

import com.anycomp.marketplace.entity.Buyer;
import com.anycomp.marketplace.exception.NotFoundException;
import com.anycomp.marketplace.repository.BuyerRepository;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;

@Service
public class BuyerService {
    private final BuyerRepository repo;
    public BuyerService(BuyerRepository repo) { this.repo = repo; }

    public Page<Buyer> findAll(Pageable pageable) { return repo.findAll(pageable); }
    public Buyer findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Buyer not found: " + id));
    }
    public Buyer create(Buyer b) { return repo.save(b); }
    public Buyer update(Long id, Buyer update) {
        Buyer b = findById(id);
        b.setName(update.getName());
        b.setEmail(update.getEmail());
        return repo.save(b);
    }
    public void delete(Long id) { repo.deleteById(id); }
}

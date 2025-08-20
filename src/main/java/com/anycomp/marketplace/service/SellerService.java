package com.anycomp.marketplace.service;

import com.anycomp.marketplace.entity.Seller;
import com.anycomp.marketplace.exception.NotFoundException;
import com.anycomp.marketplace.repository.SellerRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

@Service
public class SellerService {
    private final SellerRepository repo;
    public SellerService(SellerRepository repo) { this.repo = repo; }

    public Page<Seller> findAll(Pageable pageable) { return repo.findAll(pageable); }
    public Seller findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Seller not found: " + id));
    }
    public Seller create(Seller s) { return repo.save(s); }
    public Seller update(Long id, Seller update) {
        Seller s = findById(id);
        s.setName(update.getName());
        s.setEmail(update.getEmail());
        return repo.save(s);
    }
    public void delete(Long id) { repo.deleteById(id); }
}


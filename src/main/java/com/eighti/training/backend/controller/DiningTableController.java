package com.eighti.training.backend.controller;

import com.eighti.training.backend.model.DiningTable;
import com.eighti.training.backend.repository.DiningTableRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tables")
@CrossOrigin(origins = "http://localhost:3000")
public class DiningTableController {

    private final DiningTableRepository repo;

    public DiningTableController(DiningTableRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<DiningTable> getAllTables() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DiningTable> getById(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public DiningTable createTable(@RequestBody DiningTable diningTable) {
        return repo.save(diningTable);
    }
}

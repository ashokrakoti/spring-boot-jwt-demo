package com.example.jwtauthdemo.controller;

import com.example.jwtauthdemo.entity.Record;
import com.example.jwtauthdemo.repository.RecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/records")
public class RecordController {

    @Autowired
    private RecordRepository recordRepository;

    // READ - requires ROLE_READ
    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_READ')")
    public List<Record> getAll() {
        return recordRepository.findAll();
    }

    // CREATE - requires ROLE_WRITE
    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_WRITE')")
    public Record create(@RequestBody Record record) {
        return recordRepository.save(record);
    }

    // UPDATE - requires ROLE_WRITE
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_WRITE')")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Record updated) {
        return recordRepository.findById(id)
                .map(r -> {
                    r.setTitle(updated.getTitle());
                    r.setContent(updated.getContent());
                    recordRepository.save(r);
                    return ResponseEntity.ok(r);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE - requires ROLE_WRITE
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_WRITE')")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return recordRepository.findById(id)
                .map(r -> {
                    recordRepository.delete(r);
                    return ResponseEntity.ok().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}

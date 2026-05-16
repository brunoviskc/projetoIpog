package com.synthea.api.projetoIpog.controller;

import com.synthea.api.projetoIpog.model.MasterTableRecord;
import com.synthea.api.projetoIpog.service.MasterTableService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/master-table")
public class MasterTableController {

    private final MasterTableService service;

    public MasterTableController(MasterTableService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<Page<MasterTableRecord>> getAll(@RequestParam(required = false) UUID patientId,
                                                          Pageable pageable) {
        if (patientId != null) {
            return ResponseEntity.ok(service.findByPatientId(patientId, pageable));
        }

        return ResponseEntity.ok(service.findAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MasterTableRecord> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<MasterTableRecord> create(@RequestBody MasterTableRecord record) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(record));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MasterTableRecord> update(@PathVariable UUID id, @RequestBody MasterTableRecord record) {
        return ResponseEntity.ok(service.update(id, record));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
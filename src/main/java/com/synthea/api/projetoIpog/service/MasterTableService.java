package com.synthea.api.projetoIpog.service;

import com.synthea.api.projetoIpog.model.MasterTableRecord;
import com.synthea.api.projetoIpog.repository.MasterTableRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Duration;
import java.time.LocalDate;
import java.time.Period;
import java.util.UUID;

@Service
@Transactional
public class MasterTableService {

    private final MasterTableRepository repository;

    public MasterTableService(MasterTableRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public Page<MasterTableRecord> findAll(Pageable pageable) {
        Page<MasterTableRecord> page = repository.findAll(pageable);
        page.forEach(this::enrichRecord);
        return page;
    }

    @Transactional(readOnly = true)
    public Page<MasterTableRecord> findByPatientId(UUID patientId, Pageable pageable) {
        Page<MasterTableRecord> page = repository.findByPatientId(patientId, pageable);
        page.forEach(this::enrichRecord);
        return page;
    }

    @Transactional(readOnly = true)
    public MasterTableRecord findById(UUID id) {
        MasterTableRecord record = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro não encontrado: " + id));
        return enrichRecord(record);
    }

    public MasterTableRecord save(MasterTableRecord record) {
        record.setId(null);
        MasterTableRecord saved = repository.save(record);
        return enrichRecord(saved);
    }

    public MasterTableRecord update(UUID id, MasterTableRecord record) {
        MasterTableRecord existing = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro não encontrado: " + id));

        BeanUtils.copyProperties(record, existing, "id");
        MasterTableRecord saved = repository.save(existing);
        return enrichRecord(saved);
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro não encontrado: " + id);
        }
        repository.deleteById(id);
    }

    public MasterTableRecord enrichRecord(MasterTableRecord record) {
        if (record.getBirthdate() != null) {
            record.setAge(Period.between(record.getBirthdate(), LocalDate.now()).getYears());
        } else {
            record.setAge(null);
        }

        if (record.getStart() != null && record.getStop() != null) {
            Duration duration = Duration.between(record.getStart(), record.getStop());
            record.setElapsedTimeMinutes(duration.toMinutes());
            record.setElapsedTimeHours(duration.toHours());
        } else {
            record.setElapsedTimeMinutes(null);
            record.setElapsedTimeHours(null);
        }

        return record;
    }
}
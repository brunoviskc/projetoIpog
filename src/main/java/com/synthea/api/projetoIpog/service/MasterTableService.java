package com.synthea.api.projetoIpog.service;

import com.synthea.api.dto.MasterTableResponseDTO;
import com.synthea.api.model.MasterTableRecord;
import com.synthea.api.repository.MasterTableRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.Duration;
import java.time.Period;

@Service
public class MasterTableService {

    private final MasterTableRepository repository;

    public MasterTableService(MasterTableRepository repository) {
        this.repository = repository;
    }

    public MasterTableResponseDTO enrichRecord(MasterTableRecord record) {
        MasterTableResponseDTO dto = new MasterTableResponseDTO();
        BeanUtils.copyProperties(record, dto);

        // Regra Seção 4: Cálculo da Idade (AGE)
        if (record.getBirthdate() != null) {
            dto.setAge(Period.between(record.getBirthdate(), LocalDate.now()).getYears());
        }

        // Regra Seção 4: Cálculo do tempo decorrido do encontro
        if (record.getStart() != null && record.getStop() != null) {
            Duration duration = Duration.between(record.getStart(), record.getStop());
            dto.setElapsedTimeMinutes(duration.toMinutes());
            dto.setElapsedTimeHours(duration.toHours());
        }

        return dto;
    }

    // Métodos padrão de persistência do CRUD (Save, Update, Delete) devem ser implementados aqui.
}
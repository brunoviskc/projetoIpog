package com.synthea.api.projetoIpog.mcp;

import com.synthea.api.projetoIpog.model.MasterTableRecord;
import com.synthea.api.projetoIpog.repository.MasterTableRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class McpSchemaService {

    private final MasterTableRepository repository;

    public McpSchemaService(MasterTableRepository repository) {
        this.repository = repository;
    }

    public Map<String, Object> getPatientHistoryContent(String patientId) {
        UUID uuid;
        try {
            uuid = UUID.fromString(patientId);
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "UUID inválido para patientId");
        }

        List<MasterTableRecord> records = repository.findByPatientId(
                uuid,
                PageRequest.of(0, 50, Sort.by(Sort.Direction.DESC, "start"))
        ).getContent();

        return Map.of(
                "patientId", patientId,
                "count", records.size(),
                "items", records
        );
    }

    public Map<String, Object> getFinancialSummary() {
        return Map.of(
                "recordCount", repository.count(),
                "distinctPatients", repository.countDistinctByPatientIdIsNotNull(),
                "healthcareExpensesTotal", safe(repository.sumHealthcareExpenses()),
                "healthcareCoverageTotal", safe(repository.sumHealthcareCoverage()),
                "averageHealthcareExpenses", safe(repository.averageHealthcareExpenses())
        );
    }

    private double safe(Double value) {
        return value == null ? 0.0d : value;
    }
}
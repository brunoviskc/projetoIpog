package com.synthea.api.projetoIpog.repository;

import com.synthea.api.projetoIpog.model.MasterTableRecord;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.UUID;

public interface MasterTableRepository extends JpaRepository<MasterTableRecord, UUID> {

    Page<MasterTableRecord> findByPatientId(UUID patientId, Pageable pageable);

    long countDistinctByPatientIdIsNotNull();

    @Query("select coalesce(sum(r.healthcareExpenses), 0) from MasterTableRecord r")
    Double sumHealthcareExpenses();

    @Query("select coalesce(sum(r.healthcareCoverage), 0) from MasterTableRecord r")
    Double sumHealthcareCoverage();

    @Query("select coalesce(avg(r.healthcareExpenses), 0) from MasterTableRecord r")
    Double averageHealthcareExpenses();
}
package com.synthea.api.projetoIpog.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.UUID;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "master_table")
public class MasterTableRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id; // Chave primária interna gerada para controle do CRUD

    // --- 3.1 DADOS DEMOGRÁFICOS (PÁTIENTS) ---
    @Column(name = "PATIENT", nullable = false)
    private UUID patientId;

    private LocalDate birthdate;
    private LocalDate deathdate;
    private String first;
    private String last;
    private String gender;
    private Double healthcareExpenses;
    private Double healthcareCoverage;
    private Integer income;

    // --- 3.2 CONSULTAS / INTERNAÇÕES (ENCOUNTERS) ---
    @Column(name = "ENCOUNTER")
    private UUID encounterId;

    private LocalDateTime start;
    private LocalDateTime stop;
    private String encounterclass;
    private String code;
    private String description;
    private Double totalClaimCost;

    // --- CHAVES DE LIGAÇÃO E CONTEXTO ---
    @Column(name = "PROVIDER")
    private UUID providerId;

    @Column(name = "ORGANIZATION")
    private UUID organizationId;

    @Column(name = "PAYER")
    private UUID payerId;

    // --- 3.6 DIAGNÓSTICOS (CONDITIONS) ---
    @Column(name = "START_condition")
    private LocalDate startCondition;

    @Column(name = "STOP_condition")
    private LocalDate stopCondition;

    @Column(name = "CODE_condition")
    private String codeCondition;

    @Column(name = "DESCRIPTION_condition")
    private String descriptionCondition;

    // --- 3.7 MEDICAMENTOS (MEDICATIONS) ---
    @Column(name = "START_medication")
    private LocalDate startMedication;

    @Column(name = "STOP_medication")
    private LocalDate stopMedication;

    @Column(name = "CODE_medication")
    private String codeMedication;

    @Column(name = "DESCRIPTION_medication")
    private String descriptionMedication;
    private Double totalcost;

    // --- 3.8 PROCEDIMENTOS (PROCEDURES) ---
    @Column(name = "START_procedure")
    private LocalDateTime startProcedure;

    @Column(name = "STOP_procedure")
    private LocalDateTime stopProcedure;

    @Column(name = "CODE_procedure")
    private String codeProcedure;

    @Column(name = "DESCRIPTION_procedure")
    private String descriptionProcedure;
}
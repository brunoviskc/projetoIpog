package com.synthea.api.projetoIpog.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Entity
@Table(name = "master_table")
public class MasterTableRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "PATIENT", nullable = false)
    private UUID patientId;

    private LocalDate birthdate;
    private LocalDate deathdate;
    private String ssn;
    private String drivers;
    private String passport;
    private String prefix;
    private String first;
    private String middle;
    private String last;
    private String suffix;
    private String maiden;
    private String marital;
    private String race;
    private String ethnicity;
    private String gender;
    private String birthplace;
    private String address;
    private String city;
    private String state;
    private String county;
    private String fips;
    private String zip;
    private Double lat;
    private Double lon;
    private Double healthcareExpenses;
    private Double healthcareCoverage;
    private Integer income;

    @Column(name = "ENCOUNTER")
    private UUID encounterId;

    private LocalDateTime start;
    private LocalDateTime stop;
    @Column(name = "ORGANIZATION")
    private UUID organizationId;
    @Column(name = "PROVIDER")
    private UUID providerId;
    @Column(name = "PAYER")
    private UUID payerId;
    private String encounterclass;
    private String code;
    private String description;
    private Double baseEncounterCost;
    private Double totalClaimCost;
    private Double payerCoverage;
    private String reasonCode;
    private String reasonDescription;

    @Column(name = "ORGANIZATION_provider")
    private UUID organizationProvider;
    @Column(name = "NAME")
    private String name;
    @Column(name = "GENDER_provider")
    private String genderProvider;
    @Column(name = "SPECIALITY")
    private String speciality;
    @Column(name = "ADDRESS_provider")
    private String addressProvider;
    @Column(name = "CITY_provider")
    private String cityProvider;
    @Column(name = "STATE_provider")
    private String stateProvider;
    @Column(name = "ZIP_provider")
    private String zipProvider;
    @Column(name = "LAT_provider")
    private Double latProvider;
    @Column(name = "LON_provider")
    private Double lonProvider;
    @Column(name = "ENCOUNTERS")
    private Integer encounters;
    @Column(name = "PROCEDURES")
    private Integer procedures;

    @Column(name = "NAME_org")
    private String nameOrg;
    @Column(name = "ADDRESS_org")
    private String addressOrg;
    @Column(name = "CITY_org")
    private String cityOrg;
    @Column(name = "STATE_org")
    private String stateOrg;
    @Column(name = "ZIP_org")
    private String zipOrg;
    @Column(name = "LAT_org")
    private Double latOrg;
    @Column(name = "LON_org")
    private Double lonOrg;
    private String phone;
    private Double revenue;
    private Integer utilization;

    @Column(name = "NAME_payer")
    private String namePayer;
    private String ownership;
    @Column(name = "ADDRESS_payer")
    private String addressPayer;
    @Column(name = "CITY_payer")
    private String cityPayer;
    @Column(name = "STATE_HEADQUARTERED")
    private String stateHeadquartered;
    @Column(name = "ZIP_payer")
    private String zipPayer;
    @Column(name = "PHONE_payer")
    private String phonePayer;
    private Double amountCovered;
    private Double amountUncovered;
    @Column(name = "REVENUE_payer")
    private Double revenuePayer;
    private Integer coveredEncounters;
    private Integer uncoveredEncounters;
    private Integer coveredMedications;
    private Integer uncoveredMedications;
    private Integer coveredProcedures;
    private Integer uncoveredProcedures;
    private Integer coveredImmunizations;
    private Integer uncoveredImmunizations;
    private Integer uniqueCustomers;
    @Column(name = "QOLS_AVG")
    private Double qolsAvg;
    private Integer memberMonths;

    @Column(name = "START_condition")
    private LocalDate startCondition;
    @Column(name = "STOP_condition")
    private LocalDate stopCondition;
    @Column(name = "SYSTEM")
    private String system;
    @Column(name = "CODE_condition")
    private String codeCondition;
    @Column(name = "DESCRIPTION_condition")
    private String descriptionCondition;

    @Column(name = "START_medication")
    private LocalDate startMedication;
    @Column(name = "STOP_medication")
    private LocalDate stopMedication;
    @Column(name = "PAYER_medication")
    private UUID payerMedication;
    @Column(name = "CODE_medication")
    private String codeMedication;
    @Column(name = "DESCRIPTION_medication")
    private String descriptionMedication;
    @Column(name = "BASE_COST")
    private Double baseCost;
    @Column(name = "PAYER_COVERAGE_medication")
    private Double payerCoverageMedication;
    @Column(name = "DISPENSES")
    private Integer dispenses;
    @Column(name = "TOTALCOST")
    private Double totalCost;
    @Column(name = "REASONCODE_medication")
    private String reasonCodeMedication;
    @Column(name = "REASONDESCRIPTION_medication")
    private String reasonDescriptionMedication;

    @Column(name = "START_procedure")
    private LocalDateTime startProcedure;
    @Column(name = "STOP_procedure")
    private LocalDateTime stopProcedure;
    @Column(name = "SYSTEM_procedure")
    private String systemProcedure;
    @Column(name = "CODE_procedure")
    private String codeProcedure;
    @Column(name = "DESCRIPTION_procedure")
    private String descriptionProcedure;
    @Column(name = "BASE_COST_procedure")
    private Double baseCostProcedure;
    @Column(name = "REASONCODE_procedure")
    private String reasonCodeProcedure;
    @Column(name = "REASONDESCRIPTION_procedure")
    private String reasonDescriptionProcedure;

    @Transient
    private Integer age;

    @Transient
    private Long elapsedTimeMinutes;

    @Transient
    private Long elapsedTimeHours;
}
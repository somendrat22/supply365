package com.supply365.common.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@MappedSuperclass
public abstract class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    private String companyId; // COMP-001, COMP-002
    private String companyName;
    private String legalName;
    private String companyEmail;
    private String contactNumber;
    private String website;
    private String address;
    private String logoImageLink;
    private String taxIdentificationNumber;
    private String registrationNumber;
    private String country;
    private String currency;
    private String status;
    private String description;
}



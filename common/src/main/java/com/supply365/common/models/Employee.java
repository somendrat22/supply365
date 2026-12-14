package com.supply365.common.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "employees")
@Entity
public class Employee extends User{
    private String employeeId;
    private String designation;
    @ManyToOne
    private Company company;
    @ManyToOne
    private Employee manager;
    private LocalDate joiningDate;
    private String organisation;
    private String costCenter;
    private String baseLocation;
}

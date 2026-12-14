package com.supply365.common.models;


import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "supplier-companies")
@Entity
public class SupplierCompany extends Company{
    private String supplierCategory;
    private String supplierType;
    private String paymentTerms;
    private String paymentMethod;
    private String onboardingStatus;
    private String contractStartDate;
    private String contractEndDate;
    private double rating;
    private Integer leadTimeInDays;
    private double minimumOrderValue;

}

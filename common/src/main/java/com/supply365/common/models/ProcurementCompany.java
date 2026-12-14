package com.supply365.common.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "procurement-companies")
public class ProcurementCompany extends Company{
    private String procurementCode;
    private String procurementType;
    private String defaultPaymentTerms;
    private String defaultCurrency;
    private String approvalRequired;
    private String approvalWorkflowId;
    private String purchaseOrderPrefix;
    private String defaultDeliveryAddressId;
    private String creditLimit;
    private String fiscalYearStart;
}

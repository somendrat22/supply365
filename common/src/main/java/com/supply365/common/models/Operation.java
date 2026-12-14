package com.supply365.common.models;

import com.supply365.common.enums.OperationType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "operations")
public class Operation extends Record{
    private String operationId;
    @Column(unique = true)
    private String operationName;
    private OperationType operationType;
}

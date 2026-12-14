package com.supply365.common.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table(name = "activities")
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Data
public class Activity extends Global{
    private String action;
    private User user;
}

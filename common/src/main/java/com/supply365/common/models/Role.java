package com.supply365.common.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "roles")
@Entity
public class Role extends Record {
    private String roleName;
    // What relationship will role model pov what relationship role model will have with operation model
    @OneToMany
    private List<Operation> permissions; // This role is having what access to what all operations
}

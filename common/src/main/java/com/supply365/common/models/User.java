package com.supply365.common.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@MappedSuperclass
public abstract class User extends Record{
    private String userId;
    private String userName;
    private String workEmail;
    private String personalEmail;
    private String password;
    private String phoneNumber;
    private String address;
    @ManyToMany
    private List<Role> roles;
}

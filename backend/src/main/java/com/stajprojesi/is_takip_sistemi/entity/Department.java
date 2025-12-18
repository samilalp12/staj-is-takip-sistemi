package com.stajprojesi.is_takip_sistemi.entity;

import com.stajprojesi.is_takip_sistemi.enums.Status;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "departments")
@AttributeOverride(name = "id", column = @Column(name = "department_id"))
public class Department extends BaseEntity {

    @Column(nullable = false, length = 100)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING) // Enum'ı String olarak saklar ('Active' gibi)
    private Status status; // Status enum'ını oluşturmak gerekir. (Active, Inactive)

    private Long managerId; 
}
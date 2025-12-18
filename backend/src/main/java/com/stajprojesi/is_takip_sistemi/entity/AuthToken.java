package com.stajprojesi.is_takip_sistemi.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "auth_tokens")
@AttributeOverride(name = "id", column = @Column(name = "token_id"))
public class AuthToken extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @Column(name = "token_selector", nullable = false, unique = true)
    private String tokenSelector; // Token'ı bulmak için anahtar

    @Column(name = "token_hash", nullable = false)
    private String tokenHash; // Güvenlik için hashlenmiş hali

    @Column(name = "expires_at", nullable = false)
    private LocalDateTime expiresAt;
}
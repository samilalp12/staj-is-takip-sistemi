package com.stajprojesi.is_takip_sistemi.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "notifications")
@AttributeOverride(name = "id", column = @Column(name = "notification_id"))
public class Notification extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recipient_id", nullable = false)
    private Employee recipient; // Bildirimi alacak kişi

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sender_id")
    private Employee sender; // Bildirimi tetikleyen kişi (Sistem ise null olabilir)

    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;

    private String link; // Tıklayınca gidilecek sayfa (örn: /tasks/15)

    @Column(name = "is_read")
    private Boolean isRead = false; // Okundu mu?
}
package com.stajprojesi.is_takip_sistemi.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "attachments")
@AttributeOverride(name = "id", column = @Column(name = "attachment_id"))
public class Attachment extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "task_id")
    private Task task; // Göreve ait olabilir

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id")
    private Project project; // Veya Projeye ait olabilir

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    private Employee uploader; // Dosyayı yükleyen kişi

    @Column(name = "file_name", nullable = false)
    private String fileName;

    @Column(name = "file_path", nullable = false)
    private String filePath; // Sunucudaki klasör yolu

    @Column(name = "file_type", length = 100)
    private String fileType; // image/png, application/pdf

    @Column(name = "file_size")
    private Long fileSize; // Byte cinsinden boyut
}
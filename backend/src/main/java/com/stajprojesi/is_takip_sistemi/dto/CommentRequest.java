package com.stajprojesi.is_takip_sistemi.dto;

import lombok.Data;

@Data
public class CommentRequest {
    private Long taskId;    // Hangi göreve yorum yapılıyor?
    private String content; // Yorumun içeriği ne?
}
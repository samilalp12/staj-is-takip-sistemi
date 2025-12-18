package com.stajprojesi.is_takip_sistemi.controller;

import com.stajprojesi.is_takip_sistemi.dto.CommentRequest;
import com.stajprojesi.is_takip_sistemi.entity.TaskComment;
import com.stajprojesi.is_takip_sistemi.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    // Yorum Ekleme: POST /comments
    @PostMapping
    public ResponseEntity<TaskComment> addComment(@RequestBody CommentRequest request) {
        // Giriş yapan kullanıcının mailini alıyoruz
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        
        return ResponseEntity.ok(commentService.addComment(request, email));
    }

    // Bir görevin yorumlarını getirme: GET /comments/task/{taskId}
    @GetMapping("/task/{taskId}")
    public ResponseEntity<List<TaskComment>> getComments(@PathVariable Long taskId) {
        return ResponseEntity.ok(commentService.getCommentsByTask(taskId));
    }
}
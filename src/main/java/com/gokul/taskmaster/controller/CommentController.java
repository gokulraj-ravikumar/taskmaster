package com.gokul.taskmaster.controller;

import com.gokul.taskmaster.dto.CommentRequestDto;
import com.gokul.taskmaster.dto.CommentResponseDto;
import com.gokul.taskmaster.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;

    @PostMapping("/api/tasks/{taskId}/comments")
    public ResponseEntity<CommentResponseDto> addComment(@PathVariable Long taskId, @RequestBody CommentRequestDto dto) {
        return ResponseEntity.ok(commentService.addComment(taskId, dto));
    }

    @GetMapping("/api/tasks/{taskId}/comments")
    public ResponseEntity<List<CommentResponseDto>> getCommentsForTask(@PathVariable Long taskId) {
        return ResponseEntity.ok(commentService.getCommentsForTask(taskId));
    }
}

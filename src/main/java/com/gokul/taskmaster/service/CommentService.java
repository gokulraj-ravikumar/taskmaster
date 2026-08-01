package com.gokul.taskmaster.service;

import com.gokul.taskmaster.dto.CommentRequestDto;
import com.gokul.taskmaster.dto.CommentResponseDto;
import com.gokul.taskmaster.entity.Comment;
import com.gokul.taskmaster.entity.Task;
import com.gokul.taskmaster.entity.User;
import com.gokul.taskmaster.repository.CommentRepository;
import com.gokul.taskmaster.repository.TaskRepository;
import com.gokul.taskmaster.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;

    public CommentResponseDto addComment(Long taskId, CommentRequestDto dto) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        Task task = taskRepository.findById(taskId).orElseThrow(() -> new RuntimeException("Task not found"));

        Comment comment = new Comment();
        comment.setContent(dto.getContent());
        comment.setAttachmentUrl(dto.getAttachmentUrl());
        comment.setUser(user);
        comment.setTask(task);
        Comment savedComment = commentRepository.save(comment);

        return mapToResponseDto(savedComment);
    }

    public List<CommentResponseDto> getCommentsForTask(Long taskId) {
        return commentRepository.findByTaskId(taskId)
                .stream()
                .map(this::mapToResponseDto)
                .toList();
    }

    private CommentResponseDto mapToResponseDto(Comment comment) {
        CommentResponseDto response = new CommentResponseDto();
        response.setId(comment.getId());
        response.setContent(comment.getContent());
        response.setAttachmentUrl(comment.getAttachmentUrl());
        response.setAuthorName(comment.getUser().getName());
        response.setCreatedAt(comment.getCreatedAt());
        return response;
    }
}

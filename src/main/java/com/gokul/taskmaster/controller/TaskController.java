package com.gokul.taskmaster.controller;

import com.gokul.taskmaster.dto.TaskRequestDto;
import com.gokul.taskmaster.dto.TaskResponseDto;
import com.gokul.taskmaster.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping
    public ResponseEntity<TaskResponseDto> createTask(@Valid @RequestBody TaskRequestDto dto) {
        return ResponseEntity.ok(taskService.createTask(dto));
    }

    @GetMapping
    public ResponseEntity<List<TaskResponseDto>> getMyTasks() {
        return ResponseEntity.ok(taskService.getMyTasks());
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDto> updateTask(@PathVariable Long id, @Valid @RequestBody TaskRequestDto dto) {
        return ResponseEntity.ok(taskService.updateTask(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.ok("Task deleted successfully");
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<TaskResponseDto> markTaskCompleted(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.markTaskCompleted(id));
    }

    @GetMapping("/filter")
    public ResponseEntity<List<TaskResponseDto>> filterTasks(@RequestParam String status) {
        return ResponseEntity.ok(taskService.filterTasksByStatus(status));
    }

    @GetMapping("/search")
    public ResponseEntity<List<TaskResponseDto>> searchTasks(@RequestParam String keyword) {
        return ResponseEntity.ok(taskService.searchTasks(keyword));
    }

    @PatchMapping("/{id}/assign")
    public ResponseEntity<TaskResponseDto> assignTask(@PathVariable Long id, @RequestParam String assigneeEmail) {
        return ResponseEntity.ok(taskService.assignTask(id, assigneeEmail));
    }
}

package com.gokul.taskmaster.service;

import com.gokul.taskmaster.dto.TaskRequestDto;
import com.gokul.taskmaster.dto.TaskResponseDto;
import com.gokul.taskmaster.entity.Task;
import com.gokul.taskmaster.entity.TaskStatus;
import com.gokul.taskmaster.entity.User;
import com.gokul.taskmaster.repository.TaskRepository;
import com.gokul.taskmaster.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskResponseDto createTask(TaskRequestDto dto) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setDueDate(dto.getDueDate());
        task.setUser(user);
        Task savedTask = taskRepository.save(task);

        return mapToResponseDto(savedTask);
    }

    public List<TaskResponseDto> getMyTasks() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

        List<Task> tasks = taskRepository.findByUserId(user.getId());
        return tasks.stream().map(this::mapToResponseDto).toList();
    }

    public TaskResponseDto updateTask(Long taskId, TaskRequestDto dto) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        // Security check: To make sure this task actually belongs to the logged-in user
        if (!task.getUser().getEmail().equals(email)) {
            throw new RuntimeException("You do not have permission to update this task");
        }

        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setDueDate(dto.getDueDate());

        return mapToResponseDto(taskRepository.save(task));
    }

    public void deleteTask(Long taskId) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (!task.getUser().getEmail().equals(email)) {
            throw new RuntimeException("You do not have permission to delete this task");
        }

        taskRepository.delete(task);
    }

    public TaskResponseDto markTaskCompleted(Long taskId) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (!task.getUser().getEmail().equals(email)) {
            throw new RuntimeException("You do not have permission to update this task");
        }

        task.setStatus(TaskStatus.COMPLETED);
        return mapToResponseDto(taskRepository.save(task));
    }

    private TaskResponseDto mapToResponseDto(Task task) {
        TaskResponseDto response = new TaskResponseDto();
        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setDueDate(task.getDueDate());
        response.setStatus(task.getStatus().name());

        return response;
    }

}

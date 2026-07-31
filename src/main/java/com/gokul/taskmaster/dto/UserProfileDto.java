package com.gokul.taskmaster.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserProfileDto {
    @NotBlank(message = "Name cannot be empty")
    private String name;

    private String email;
}
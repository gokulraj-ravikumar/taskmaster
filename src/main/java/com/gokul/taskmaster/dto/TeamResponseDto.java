package com.gokul.taskmaster.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class TeamResponseDto {
    private Long id;
    private String name;
    private List<String> members; // Members name
}

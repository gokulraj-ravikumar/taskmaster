package com.gokul.taskmaster.controller;

import com.gokul.taskmaster.dto.TeamRequestDto;
import com.gokul.taskmaster.dto.TeamResponseDto;
import com.gokul.taskmaster.service.TeamService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teams")
@RequiredArgsConstructor
public class TeamController {
    private final TeamService teamService;

    @PostMapping("/create")
    public ResponseEntity<TeamResponseDto> createTeam(@Valid @RequestBody TeamRequestDto dto) {
        return ResponseEntity.ok(teamService.createTeam(dto));
    }

    @PostMapping("/add-member")
    public ResponseEntity<TeamResponseDto> addMemberToTeam(@RequestParam Long teamId, @RequestParam String memberEmail) {
        return ResponseEntity.ok(teamService.addMemberToTeam(teamId, memberEmail));
    }

    @GetMapping
    public ResponseEntity<List<TeamResponseDto>> getAllTeams() {
        return ResponseEntity.ok(teamService.getAllTeams());
    }
}

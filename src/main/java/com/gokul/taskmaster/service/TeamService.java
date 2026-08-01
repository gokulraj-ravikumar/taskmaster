package com.gokul.taskmaster.service;

import com.gokul.taskmaster.dto.TeamRequestDto;
import com.gokul.taskmaster.dto.TeamResponseDto;
import com.gokul.taskmaster.entity.Team;
import com.gokul.taskmaster.entity.User;
import com.gokul.taskmaster.repository.TeamRepository;
import com.gokul.taskmaster.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeamService {
    private final TeamRepository teamRepository;
    private final UserRepository userRepository;

    public TeamResponseDto createTeam(TeamRequestDto dto) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

        Team team = new Team();
        team.setName(dto.getName());
        team.getMembers().add(user); // Add the creator as a member

        Team savedTeam = teamRepository.save(team);

        return mapToResponseDto(savedTeam);
    }

    public TeamResponseDto addMemberToTeam(Long teamID, String memberEmail) {
        Team team = teamRepository.findById(teamID).orElseThrow(() -> new RuntimeException("Team not found"));
        User user = userRepository.findByEmail(memberEmail).orElseThrow(() -> new RuntimeException("User not found"));
        team.getMembers().add(user);

        Team savedTeam = teamRepository.save(team);
        return mapToResponseDto(savedTeam);
    }

    public List<TeamResponseDto> getAllTeams() {
        return teamRepository.findAll().stream().map(this::mapToResponseDto).toList();
    }

    private TeamResponseDto mapToResponseDto(Team team) {
        TeamResponseDto response = new TeamResponseDto();
        response.setId(team.getId());
        response.setName(team.getName());
        response.setMembers(team.getMembers().stream().map(User::getName).toList());

        return response;
    }
}

package com.taskmanager.service.impl;

import com.taskmanager.dto.request.CreateTeamRequest;
import com.taskmanager.dto.request.InviteMemberRequest;
import com.taskmanager.dto.request.UpdateTeamRequest;
import com.taskmanager.dto.response.TeamResponse;
import com.taskmanager.entity.*;
import com.taskmanager.exception.BadRequestException;
import com.taskmanager.exception.ResourceNotFoundException;
import com.taskmanager.repository.TeamMemberRepository;
import com.taskmanager.repository.TeamRepository;
import com.taskmanager.repository.UserRepository;
import com.taskmanager.service.NotificationService;
import com.taskmanager.service.TeamService;
import com.taskmanager.service.mapper.TeamMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class TeamServiceImpl implements TeamService {

    private final TeamRepository teamRepository;
    private final UserRepository userRepository;
    private final TeamMemberRepository teamMemberRepository;
    private final TeamMapper teamMapper;
    private final NotificationService notificationService;

    @Override
    public TeamResponse createTeam(String ownerEmail, CreateTeamRequest request) {
        log.info("Creating team: {}", request.getName());

        User owner = userRepository.findByEmail(ownerEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Owner not found"));

        Team team = Team.builder()
                .name(request.getName())
                .description(request.getDescription())
                .owner(owner)
                .build();

        team = teamRepository.save(team);

        // Add owner as team member
        TeamMember ownerMember = TeamMember.builder()
                .team(team)
                .user(owner)
                .role(Role.ROLE_MANAGER)
                .build();
        teamMemberRepository.save(ownerMember);

        return teamMapper.toTeamResponse(team);
    }

    @Override
    @Transactional(readOnly = true)
    public TeamResponse getTeamById(Long teamId) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new ResourceNotFoundException("Team not found with ID: " + teamId));
        return teamMapper.toTeamResponse(team);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TeamResponse> getAllTeams() {
        return teamRepository.findAll().stream()
                .map(teamMapper::toTeamResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<TeamResponse> getUserTeams(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return teamRepository.findTeamsByMember(user).stream()
                .map(teamMapper::toTeamResponse)
                .collect(Collectors.toList());
    }

    @Override
    public TeamResponse updateTeam(Long teamId, UpdateTeamRequest request) {
        log.info("Updating team with ID: {}", teamId);

        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new ResourceNotFoundException("Team not found"));

        if (request.getName() != null) {
            team.setName(request.getName());
        }
        if (request.getDescription() != null) {
            team.setDescription(request.getDescription());
        }

        team = teamRepository.save(team);
        return teamMapper.toTeamResponse(team);
    }

    @Override
    public void deleteTeam(Long teamId) {
        log.info("Deleting team with ID: {}", teamId);

        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new ResourceNotFoundException("Team not found"));

        teamRepository.delete(team);
    }

    @Override
    public void inviteMember(Long teamId, InviteMemberRequest request, String inviterEmail) {
        log.info("Inviting member to team: {}", teamId);

        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new ResourceNotFoundException("Team not found"));

        User newMember = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (teamMemberRepository.existsByTeamAndUser(team, newMember)) {
            throw new BadRequestException("User is already a member of this team");
        }

        TeamMember teamMember = TeamMember.builder()
                .team(team)
                .user(newMember)
                .role(Role.ROLE_MEMBER)
                .build();
        teamMemberRepository.save(teamMember);

        // Send notification
        notificationService.createNotification(
                newMember,
                "You have been invited to join team: " + team.getName(),
                NotificationType.TEAM_INVITE
        );

        log.info("Member invited successfully");
    }

    @Override
    public void removeMember(Long teamId, Long userId) {
        log.info("Removing member from team: {}", teamId);

        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new ResourceNotFoundException("Team not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        TeamMember teamMember = teamMemberRepository.findByTeamAndUser(team, user)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found in this team"));

        teamMemberRepository.delete(teamMember);
    }

    @Override
    public void acceptInvitation(Long teamId, String userEmail) {
        log.info("User accepting team invitation for team: {}", teamId);
        // Already handled during invitation process
    }

    @Override
    @Transactional(readOnly = true)
    public List<TeamResponse> getTeamsForUser(String userEmail) {
        return getUserTeams(userEmail);
    }
}

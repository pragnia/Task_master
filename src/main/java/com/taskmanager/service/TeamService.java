package com.taskmanager.service;

import com.taskmanager.dto.request.CreateTeamRequest;
import com.taskmanager.dto.request.InviteMemberRequest;
import com.taskmanager.dto.request.UpdateTeamRequest;
import com.taskmanager.dto.response.TeamResponse;

import java.util.List;

public interface TeamService {

    TeamResponse createTeam(String ownerEmail, CreateTeamRequest request);

    TeamResponse getTeamById(Long teamId);

    List<TeamResponse> getAllTeams();

    List<TeamResponse> getUserTeams(String userEmail);

    TeamResponse updateTeam(Long teamId, UpdateTeamRequest request);

    void deleteTeam(Long teamId);

    void inviteMember(Long teamId, InviteMemberRequest request, String inviterEmail);

    void removeMember(Long teamId, Long userId);

    void acceptInvitation(Long teamId, String userEmail);

    List<TeamResponse> getTeamsForUser(String userEmail);
}

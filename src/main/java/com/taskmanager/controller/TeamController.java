package com.taskmanager.controller;

import com.taskmanager.dto.request.CreateTeamRequest;
import com.taskmanager.dto.request.InviteMemberRequest;
import com.taskmanager.dto.request.UpdateTeamRequest;
import com.taskmanager.dto.response.ApiResponse;
import com.taskmanager.dto.response.TeamResponse;
import com.taskmanager.service.TeamService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teams")
@RequiredArgsConstructor
@Tag(name = "Team Management", description = "Team and member management")
public class TeamController {

    private final TeamService teamService;

    @PostMapping
    @Operation(summary = "Create a new team")
    public ResponseEntity<ApiResponse<TeamResponse>> createTeam(
            @Valid @RequestBody CreateTeamRequest request,
            Authentication authentication) {
        TeamResponse response = teamService.createTeam(authentication.getName(), request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<TeamResponse>builder()
                        .success(true)
                        .message("Team created successfully")
                        .data(response)
                        .statusCode(HttpStatus.CREATED.value())
                        .build());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get team by ID")
    public ResponseEntity<ApiResponse<TeamResponse>> getTeamById(@PathVariable Long id) {
        TeamResponse response = teamService.getTeamById(id);
        return ResponseEntity.ok(ApiResponse.<TeamResponse>builder()
                .success(true)
                .message("Team retrieved successfully")
                .data(response)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping
    @Operation(summary = "Get all user teams")
    public ResponseEntity<ApiResponse<List<TeamResponse>>> getUserTeams(Authentication authentication) {
        List<TeamResponse> response = teamService.getUserTeams(authentication.getName());
        return ResponseEntity.ok(ApiResponse.<List<TeamResponse>>builder()
                .success(true)
                .message("Teams retrieved successfully")
                .data(response)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update team")
    public ResponseEntity<ApiResponse<TeamResponse>> updateTeam(
            @PathVariable Long id,
            @Valid @RequestBody UpdateTeamRequest request) {
        TeamResponse response = teamService.updateTeam(id, request);
        return ResponseEntity.ok(ApiResponse.<TeamResponse>builder()
                .success(true)
                .message("Team updated successfully")
                .data(response)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete team")
    public ResponseEntity<ApiResponse<Void>> deleteTeam(@PathVariable Long id) {
        teamService.deleteTeam(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .success(true)
                .message("Team deleted successfully")
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @PostMapping("/{id}/invite")
    @Operation(summary = "Invite member to team")
    public ResponseEntity<ApiResponse<Void>> inviteMember(
            @PathVariable Long id,
            @Valid @RequestBody InviteMemberRequest request,
            Authentication authentication) {
        teamService.inviteMember(id, request, authentication.getName());
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .success(true)
                .message("Member invited successfully")
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @DeleteMapping("/{teamId}/members/{userId}")
    @Operation(summary = "Remove member from team")
    public ResponseEntity<ApiResponse<Void>> removeMember(
            @PathVariable Long teamId,
            @PathVariable Long userId) {
        teamService.removeMember(teamId, userId);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .success(true)
                .message("Member removed successfully")
                .statusCode(HttpStatus.OK.value())
                .build());
    }
}

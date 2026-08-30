package com.taskmanager.service;

import com.taskmanager.dto.request.CreateProjectRequest;
import com.taskmanager.dto.request.UpdateProjectRequest;
import com.taskmanager.dto.response.ProjectResponse;

import java.util.List;

public interface ProjectService {
    ProjectResponse createProject(CreateProjectRequest request);
    ProjectResponse getProjectById(Long projectId);
    List<ProjectResponse> getProjectsByTeam(Long teamId);
    ProjectResponse updateProject(Long projectId, UpdateProjectRequest request);
    void deleteProject(Long projectId);
    List<ProjectResponse> getAllProjects();
}

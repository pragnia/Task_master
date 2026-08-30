package com.taskmanager.service.mapper;

import com.taskmanager.dto.response.ProjectResponse;
import com.taskmanager.entity.Project;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring", uses = TeamMapper.class)
public interface ProjectMapper {

    ProjectMapper INSTANCE = Mappers.getMapper(ProjectMapper.class);

    @Mapping(source = "tasks", target = "taskCount", qualifiedByName = "tasksCount")
    ProjectResponse toProjectResponse(Project project);
}

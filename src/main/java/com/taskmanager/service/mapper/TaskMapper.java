package com.taskmanager.service.mapper;

import com.taskmanager.dto.response.TaskResponse;
import com.taskmanager.entity.Task;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring", uses = {UserMapper.class, ProjectMapper.class, CommentMapper.class, AttachmentMapper.class})
public interface TaskMapper {

    TaskMapper INSTANCE = Mappers.getMapper(TaskMapper.class);

    @Mapping(source = "comments", target = "commentCount", qualifiedByName = "commentsCount")
    @Mapping(source = "attachments", target = "attachmentCount", qualifiedByName = "attachmentsCount")
    TaskResponse toTaskResponse(Task task);
}

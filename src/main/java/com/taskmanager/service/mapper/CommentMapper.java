package com.taskmanager.service.mapper;

import com.taskmanager.dto.response.CommentResponse;
import com.taskmanager.entity.Comment;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring", uses = UserMapper.class)
public interface CommentMapper {

    CommentMapper INSTANCE = Mappers.getMapper(CommentMapper.class);

    CommentResponse toCommentResponse(Comment comment);

    Comment toComment(CommentResponse commentResponse);
}

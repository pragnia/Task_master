package com.taskmanager.service.mapper;

import com.taskmanager.dto.response.UserResponse;
import com.taskmanager.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    UserResponse toUserResponse(User user);

    User toUser(UserResponse userResponse);
}

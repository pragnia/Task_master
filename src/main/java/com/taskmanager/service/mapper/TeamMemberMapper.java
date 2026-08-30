package com.taskmanager.service.mapper;

import com.taskmanager.dto.response.TeamMemberResponse;
import com.taskmanager.entity.TeamMember;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring", uses = UserMapper.class)
public interface TeamMemberMapper {

    TeamMemberMapper INSTANCE = Mappers.getMapper(TeamMemberMapper.class);

    TeamMemberResponse toTeamMemberResponse(TeamMember teamMember);
}

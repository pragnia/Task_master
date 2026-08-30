package com.taskmanager.service.mapper;

import com.taskmanager.dto.response.TeamResponse;
import com.taskmanager.entity.Team;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring", uses = {UserMapper.class, TeamMemberMapper.class})
public interface TeamMapper {

    TeamMapper INSTANCE = Mappers.getMapper(TeamMapper.class);

    @Mapping(source = "members", target = "members")
    @Mapping(source = "members", target = "memberCount", qualifiedByName = "teamMembersCount")
    TeamResponse toTeamResponse(Team team);
}

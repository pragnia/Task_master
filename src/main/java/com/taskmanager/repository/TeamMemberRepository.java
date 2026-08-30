package com.taskmanager.repository;

import com.taskmanager.entity.Team;
import com.taskmanager.entity.TeamMember;
import com.taskmanager.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TeamMemberRepository extends JpaRepository<TeamMember, Long> {

    @Query("SELECT tm FROM TeamMember tm WHERE tm.team = :team AND tm.user = :user")
    Optional<TeamMember> findByTeamAndUser(@Param("team") Team team, @Param("user") User user);

    @Query("SELECT tm FROM TeamMember tm WHERE tm.team = :team")
    List<TeamMember> findByTeam(@Param("team") Team team);

    boolean existsByTeamAndUser(Team team, User user);
}

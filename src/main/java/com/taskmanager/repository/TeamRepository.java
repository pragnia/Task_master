package com.taskmanager.repository;

import com.taskmanager.entity.Team;
import com.taskmanager.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long> {

    @Query("SELECT t FROM Team t WHERE t.owner = :owner")
    List<Team> findByOwner(@Param("owner") User owner);

    @Query("SELECT t FROM Team t JOIN FETCH t.members tm WHERE tm.user = :user")
    List<Team> findTeamsByMember(@Param("user") User user);
}

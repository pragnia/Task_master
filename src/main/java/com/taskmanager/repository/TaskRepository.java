package com.taskmanager.repository;

import com.taskmanager.entity.Project;
import com.taskmanager.entity.Task;
import com.taskmanager.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long>, JpaSpecificationExecutor<Task> {

    @Query("SELECT t FROM Task t WHERE t.project = :project")
    List<Task> findByProject(@Param("project") Project project);

    @Query("SELECT t FROM Task t WHERE t.assignedTo = :user")
    List<Task> findByAssignedTo(@Param("user") User user);

    @Query("SELECT t FROM Task t WHERE t.assignedBy = :user")
    List<Task> findByAssignedBy(@Param("user") User user);

    @Query("SELECT t FROM Task t WHERE t.project.team.id IN " +
           "(SELECT tm.team.id FROM TeamMember tm WHERE tm.user = :user)")
    List<Task> findTasksByTeam(@Param("user") User user);
}

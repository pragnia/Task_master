package com.taskmanager.repository;

import com.taskmanager.entity.Comment;
import com.taskmanager.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {

    @Query("SELECT c FROM Comment c WHERE c.task = :task ORDER BY c.createdAt DESC")
    List<Comment> findByTask(@Param("task") Task task);
}

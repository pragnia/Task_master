package com.taskmanager.repository;

import com.taskmanager.entity.Attachment;
import com.taskmanager.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AttachmentRepository extends JpaRepository<Attachment, Long> {

    @Query("SELECT a FROM Attachment a WHERE a.task = :task ORDER BY a.uploadedAt DESC")
    List<Attachment> findByTask(@Param("task") Task task);
}

package com.taskmanager.service.impl;

import com.taskmanager.dto.request.CreateCommentRequest;
import com.taskmanager.dto.response.CommentResponse;
import com.taskmanager.entity.Comment;
import com.taskmanager.entity.NotificationType;
import com.taskmanager.entity.Task;
import com.taskmanager.entity.User;
import com.taskmanager.exception.ResourceNotFoundException;
import com.taskmanager.repository.CommentRepository;
import com.taskmanager.repository.TaskRepository;
import com.taskmanager.repository.UserRepository;
import com.taskmanager.service.CommentService;
import com.taskmanager.service.NotificationService;
import com.taskmanager.service.mapper.CommentMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final CommentMapper commentMapper;
    private final NotificationService notificationService;

    @Override
    public CommentResponse addComment(Long taskId, CreateCommentRequest request, String userEmail) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        User author = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Comment comment = Comment.builder()
                .task(task)
                .author(author)
                .message(request.getMessage())
                .build();

        comment = commentRepository.save(comment);

        // Notify assignee
        if (task.getAssignedTo() != null && !task.getAssignedTo().getId().equals(author.getId())) {
            notificationService.createNotification(
                    task.getAssignedTo(),
                    author.getName() + " commented on task: " + task.getTitle(),
                    NotificationType.COMMENT_ADDED
            );
        }

        return commentMapper.toCommentResponse(comment);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CommentResponse> getTaskComments(Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        return commentRepository.findByTask(task).stream()
                .map(commentMapper::toCommentResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteComment(Long commentId) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ResourceNotFoundException("Comment not found"));

        commentRepository.delete(comment);
    }
}

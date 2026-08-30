package com.taskmanager.service;

import com.taskmanager.dto.response.NotificationResponse;
import com.taskmanager.entity.NotificationType;
import com.taskmanager.entity.User;

import java.util.List;

public interface NotificationService {

    void createNotification(User recipient, String message, NotificationType type);

    List<NotificationResponse> getUserNotifications(String userEmail);

    void markAsRead(Long notificationId);

    void markAllAsRead(String userEmail);

    Long getUnreadCount(String userEmail);

    void deleteNotification(Long notificationId);
}

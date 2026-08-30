package com.taskmanager.service.mapper;

import com.taskmanager.dto.response.NotificationResponse;
import com.taskmanager.entity.Notification;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface NotificationMapper {

    NotificationMapper INSTANCE = Mappers.getMapper(NotificationMapper.class);

    NotificationResponse toNotificationResponse(Notification notification);

    Notification toNotification(NotificationResponse notificationResponse);
}

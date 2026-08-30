package com.taskmanager.service.mapper;

import com.taskmanager.dto.response.AttachmentResponse;
import com.taskmanager.entity.Attachment;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring", uses = UserMapper.class)
public interface AttachmentMapper {

    AttachmentMapper INSTANCE = Mappers.getMapper(AttachmentMapper.class);

    AttachmentResponse toAttachmentResponse(Attachment attachment);

    Attachment toAttachment(AttachmentResponse attachmentResponse);
}

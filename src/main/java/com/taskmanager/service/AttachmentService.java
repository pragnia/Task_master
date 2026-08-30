package com.taskmanager.service;

import com.taskmanager.dto.response.AttachmentResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;

public interface AttachmentService {
    AttachmentResponse uploadAttachment(Long taskId, MultipartFile file, String userEmail);
    List<AttachmentResponse> getTaskAttachments(Long taskId);
    File downloadAttachment(Long attachmentId);
    void deleteAttachment(Long attachmentId);
}

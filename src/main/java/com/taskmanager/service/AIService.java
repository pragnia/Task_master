package com.taskmanager.service;

import com.taskmanager.dto.request.GenerateDescriptionRequest;
import com.taskmanager.dto.response.GenerateDescriptionResponse;

public interface AIService {
    GenerateDescriptionResponse generateDescription(GenerateDescriptionRequest request);
    String generateTaskSummary(String description);
}

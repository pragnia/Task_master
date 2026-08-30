package com.taskmanager.service.impl;

import com.taskmanager.dto.request.GenerateDescriptionRequest;
import com.taskmanager.dto.response.GenerateDescriptionResponse;
import com.taskmanager.service.AIService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AIServiceImpl implements AIService {

    @Value("${app.ai.enabled:false}")
    private boolean aiEnabled;

    @Override
    public GenerateDescriptionResponse generateDescription(GenerateDescriptionRequest request) {
        log.info("Generating description for title: {}", request.getTitle());

        if (!aiEnabled) {
            // Return a basic template if AI is not enabled
            return GenerateDescriptionResponse.builder()
                    .generatedDescription(generateBasicDescription(request.getTitle(), request.getContext()))
                    .generatedSummary(request.getTitle())
                    .build();
        }

        // TODO: Implement OpenAI integration with Spring AI
        // This would involve calling OpenAI API to generate descriptions
        return GenerateDescriptionResponse.builder()
                .generatedDescription(generateBasicDescription(request.getTitle(), request.getContext()))
                .generatedSummary(request.getTitle())
                .build();
    }

    @Override
    public String generateTaskSummary(String description) {
        // Generate a basic summary from description
        if (description == null || description.length() < 10) {
            return description;
        }

        // Take first 100 characters as summary
        return (description.length() > 100) ? description.substring(0, 100) + "..." : description;
    }

    private String generateBasicDescription(String title, String context) {
        StringBuilder description = new StringBuilder();
        description.append("Task: ").append(title).append("\n");
        
        if (context != null && !context.isEmpty()) {
            description.append("Context: ").append(context).append("\n");
        }
        
        description.append("\nDescription:\n");
        description.append("This task focuses on ").append(title).append(". ");
        description.append("Please complete this task according to the project requirements and guidelines.");

        return description.toString();
    }
}

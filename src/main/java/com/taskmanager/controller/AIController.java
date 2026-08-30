package com.taskmanager.controller;

import com.taskmanager.dto.request.GenerateDescriptionRequest;
import com.taskmanager.dto.response.ApiResponse;
import com.taskmanager.dto.response.GenerateDescriptionResponse;
import com.taskmanager.service.AIService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ai")
@RequiredArgsConstructor
@Tag(name = "AI Integration", description = "AI-powered task generation and assistance")
public class AIController {

    private final AIService aiService;

    @PostMapping("/generate-description")
    @Operation(summary = "Generate task description using AI")
    public ResponseEntity<ApiResponse<GenerateDescriptionResponse>> generateDescription(
            @Valid @RequestBody GenerateDescriptionRequest request) {
        GenerateDescriptionResponse response = aiService.generateDescription(request);
        return ResponseEntity.ok(ApiResponse.<GenerateDescriptionResponse>builder()
                .success(true)
                .message("Description generated successfully")
                .data(response)
                .statusCode(HttpStatus.OK.value())
                .build());
    }
}

package com.example.Mnemosyne.dto.response;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobStatusResponse {

    private Long jobId;
    private Long documentId;
    private String documentFilename;
    private String status;
    private Integer progressPercentage;
    private String currentStep;
    private String errorMessage;
    private Integer retryCount;
    private Integer maxRetries;
    private String estimatedTimeRemaining;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
}

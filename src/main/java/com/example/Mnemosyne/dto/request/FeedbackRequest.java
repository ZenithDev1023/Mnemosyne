package com.example.Mnemosyne.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FeedbackRequest {
    
    @NotNull(message = "Search ID is required")
    private Long searchId;
    
    @NotNull(message = "Chunk ID is required")
    private Long chunkId;
    
    @NotNull(message = "Feedback type is required")
    private String feedbackType;
    
    private String comment;
}
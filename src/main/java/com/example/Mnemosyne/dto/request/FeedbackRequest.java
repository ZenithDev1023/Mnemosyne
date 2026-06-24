package com.example.Mnemosyne.dto.request;

import com.example.Mnemosyne.model.enums.FeedbackType;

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
    private FeedbackType feedbackType;
    
    private String comment;
}
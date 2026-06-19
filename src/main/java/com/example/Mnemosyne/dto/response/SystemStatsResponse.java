package com.example.Mnemosyne.dto.response;

import java.util.List;
import java.util.Map;


import com.example.Mnemosyne.model.entity.ProcessingJob;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SystemStatsResponse {

    private Long totalDocuments;
    private Long totalChunks;
    private Long totalTokens;
    private Long totalSearches;
    private Long totalFeedback;
    private Long pendingJobs;
    private Long processingJobs;
    private Long failedJobs;
    private Integer avgProcessingTimeMs;
    private Integer avgSearchTimeMs;
    private Double cacheHitRate;
    private Map<String, Integer> documentsByType;
    private Map<String, Integer> documentsByStatus;
    private Map<String, Double> searchPerformance;
    private List<ProcessingJob> activeJobs;
    
}

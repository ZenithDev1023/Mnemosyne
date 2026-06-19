package com.example.Mnemosyne.dto.response;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SearchResponse {
    
    private Long searchId;
    private String queryText;
    private String searchType;
    private Integer resultsCount;
    private Integer executionTimeMs;
    private Boolean fromCache;
    private List<SearchResultResponse> results;
    private ExplainabilityResponse explainability;
}

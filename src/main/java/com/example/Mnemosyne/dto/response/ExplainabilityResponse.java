package com.example.Mnemosyne.dto.response;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExplainabilityResponse {

    private String chunkContent;
    private BigDecimal similarityScore;
    private BigDecimal keywordScore;
    private BigDecimal finalScore;
    private String weightCalculation;
    private Integer rankPosition;
    private Map<String, Object> similarityDetails;
    private List<String> matchedKeywords;
    private String explanation;
    
}

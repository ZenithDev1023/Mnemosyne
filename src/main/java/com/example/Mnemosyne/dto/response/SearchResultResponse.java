package com.example.Mnemosyne.dto.response;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SearchResultResponse {

    private Long chunkId;
    private Integer rankPosition;
    private String chunkContent;
    private BigDecimal similarityScore;
    private BigDecimal keywordScore;
    private BigDecimal finalScore;
    private Long documentId;
    private String documentFilename;
    private String documentType;
    private String summary;
    
}

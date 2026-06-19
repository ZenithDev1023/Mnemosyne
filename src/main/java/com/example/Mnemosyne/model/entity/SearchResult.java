package com.example.Mnemosyne.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "search_results")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SearchResult {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "rank_position", nullable = false)
    private Integer rankPosition;
    
    @Column(name = "similarity_score", precision = 5, scale = 4)
    private BigDecimal similarityScore;
    
    @Column(name = "keyword_score", precision = 5, scale = 4)
    private BigDecimal keywordScore;
    
    @Column(name = "final_score", precision = 5, scale = 4)
    private BigDecimal finalScore;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "search_id", nullable = false)
    private SearchHistory searchHistory;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "chunk_id", nullable = false)
    private DocumentChunk chunk;
}
package com.example.Mnemosyne.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import com.example.Mnemosyne.model.enums.SearchType;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "search_history")
public class SearchHistory {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "tenant_id", nullable = false, length = 50)
    private String tenantId;
    
    @Column(columnDefinition = "TEXT", nullable = false)
    private String queryText;
    
    @Column(columnDefinition = "vector(1536)")
    private String queryEmbedding; // Stored as vector type
    
    @Column(name = "results_count")
    private Integer resultsCount;
    
    @Column(name = "execution_time_ms")
    private Integer executionTimeMs;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "search_type", length = 20)
    private SearchType searchType;
    
    @Column(name = "is_cached")
    @Builder.Default
    private Boolean isCached = false;
    
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;
    
    @OneToMany(mappedBy = "searchHistory", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<SearchResult> searchResults = new ArrayList<>();
    
    @OneToMany(mappedBy = "searchHistory", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Feedback> feedbacks = new ArrayList<>();
}
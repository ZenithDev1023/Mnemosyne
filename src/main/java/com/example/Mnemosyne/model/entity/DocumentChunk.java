package com.example.Mnemosyne.model.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "document_chunks")
public class DocumentChunk {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "chunk_index", nullable = false)
    private Integer chunkIndex;
    
    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;
    
    @Column(columnDefinition = "vector(1536)")
    private String embedding; // Stored as vector type in PostgreSQL
    
    @Column(name = "token_count")
    private Integer tokenCount;
    
    @Column(name = "start_position")
    private Integer startPosition;
    
    @Column(name = "end_position")
    private Integer endPosition;
    
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "document_id", nullable = false)
    private Document document;
    
    @OneToMany(mappedBy = "chunk", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<SearchResult> searchResults = new ArrayList<>();
    
    @OneToMany(mappedBy = "chunk", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Feedback> feedbacks = new ArrayList<>();
}
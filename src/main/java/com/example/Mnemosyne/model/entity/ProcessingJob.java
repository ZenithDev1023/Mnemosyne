package com.example.Mnemosyne.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import org.apache.tomcat.util.net.openssl.ciphers.Encryption;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.example.Mnemosyne.model.enums.CurrentStep;
import com.example.Mnemosyne.model.enums.DocumentStatus;
import com.example.Mnemosyne.model.enums.JobType;

import java.time.LocalDateTime;

@Entity
@Table(name = "processing_jobs")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProcessingJob {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "job_type", length = 20, nullable = false)
    private JobType jobType;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "document_status", length = 20)
    private DocumentStatus documentStatus;

    @Column(name = "progress_percentage")
    @Builder.Default
    private Integer progressPercentage = 0;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "current_step", length = 50)
    private CurrentStep currentStep; 
    
    @Column(columnDefinition = "TEXT")
    private String errorMessage;
    
    @Column(name = "retry_count")
    @Builder.Default
    private Integer retryCount = 0;
    
    @Column(name = "max_retries")
    @Builder.Default
    private Integer maxRetries = 3;
    
    @Column(name = "priority")
    @Builder.Default
    private Integer priority = 5; // 1 = Highest, 10 = Lowest
    
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @Column(name = "processed_at")
    private LocalDateTime processedAt;
    
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "document_id", nullable = false)
    private Document document;
}
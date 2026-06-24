package com.example.Mnemosyne.dto.response;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import com.example.Mnemosyne.model.enums.DocumentStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DocumentResponse {

    private Long id;
    private String originalFilename;
    private Long fileSize;
    private String fileType;
    private DocumentStatus status;
    private String summary;
    private String documentType;
    private String sentiment;
    private List<String> topics;
    private Map<String, Object> metadata;
    private LocalDateTime uploadedAt;
    private LocalDateTime processedAt;
    private Integer chunkCount;
    private Integer totalTokens;
    
}

package com.example.Mnemosyne.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DocumentRequest {

    private String tenantId;
    private String originalFileName;
    private Long fileSize;
    private String fileType;
    private String storagePath;

    
}

package com.example.Mnemosyne.dto.update;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.example.Mnemosyne.model.enums.DocumentStatus;
import com.example.Mnemosyne.model.enums.DocumentType;
import com.fasterxml.jackson.annotation.JsonSubTypes.Type;

import io.hypersistence.utils.hibernate.type.json.JsonType;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DocumentUpdate {

    private Long id;
    private String tenantId;
    private String newFileName;
    private Long fileSize;
    private String fileType;
    private String storagePath;
    private DocumentStatus documentStatus;
    private String documentHash;
    private String summary;
    private DocumentType documentType;
    private String sentiment;
    private List<String> topics;
    private List<String> metadata;
    private LocalDateTime updatedAt;

}

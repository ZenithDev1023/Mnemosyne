package com.example.Mnemosyne.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.Mnemosyne.model.entity.DocumentChunk;
import com.example.Mnemosyne.repository.DocumentChunkRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class DocumentChunkService {

    private DocumentChunkRepository documentChunkRepository;

    public DocumentChunkService(DocumentChunkRepository documentChunkRepository) {
        this.documentChunkRepository = documentChunkRepository;
    }

    public Optional<DocumentChunk> getDocumentChunkById(Long id) {
        return documentChunkRepository.findById(id);
    }
    
}

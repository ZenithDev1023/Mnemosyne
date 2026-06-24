package com.example.Mnemosyne.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Mnemosyne.dto.update.DocumentUpdate;
import com.example.Mnemosyne.model.entity.Document;
import com.example.Mnemosyne.repository.DocumentRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class DocumentService {

    private DocumentRepository documentRepository;

    public DocumentService(DocumentRepository documentRepository) {
        this.documentRepository = documentRepository;
    }

    public boolean existsByTenantId(String tenantId) {
        return documentRepository.existsByTenantId(tenantId);
    }


    public Document saveDocument(Document document) {
        return documentRepository.save(document);
    }


    public List<Document> getAllByUserId(Long userId) {
        return documentRepository.findAllByUserId(userId);
    }

    public Document getDocumentById(Long documentId) {
        return documentRepository.findDocumentById(documentId);
    }
    
    public void deleteById(Long documentId) {
        documentRepository.deleteById(documentId);
    }

    public List<Document> getAllDocuments() {
        return documentRepository.findAll();
    }


    public Document reprocessDocument(DocumentUpdate documentUpdate) {
        Document document = documentRepository.findDocumentById(documentUpdate.getId());

        document.setTenantId(documentUpdate.getTenantId());
        document.setOriginalFileName(documentUpdate.getNewFileName());
        document.setFileSize(documentUpdate.getFileSize());
        document.setFileType(documentUpdate.getFileType());
        document.setStoragePath(documentUpdate.getStoragePath());
        document.setDocumentStatus(documentUpdate.getDocumentStatus());
        document.setDocumentHash(documentUpdate.getDocumentHash());
        document.setDocumentType(documentUpdate.getDocumentType());
        document.setTopics(documentUpdate.getTopics());
        document.setMetadata(documentUpdate.getMetadata());
        document.setUpdatedAt(LocalDateTime.now());

        return document;

    }
}

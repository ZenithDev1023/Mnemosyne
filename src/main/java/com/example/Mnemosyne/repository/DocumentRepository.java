package com.example.Mnemosyne.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Mnemosyne.model.entity.Document;


@Repository
public interface DocumentRepository extends JpaRepository<Document, Long> {
    
    List<Document> findDocumentsByUserId(Long userId);
    Document findDocumentByTenantId(String tenantId);

    Document findDocumentById(Long documentId);

    List<Document> findAllByUserId(Long userId);

    boolean existsByTenantId(String tenantId);

    void deleteById(Long documentId);

}

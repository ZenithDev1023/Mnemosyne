package com.example.Mnemosyne.controller;


import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.Mnemosyne.dto.request.DocumentRequest;
import com.example.Mnemosyne.dto.response.DocumentResponse;
import com.example.Mnemosyne.model.entity.Document;
import com.example.Mnemosyne.model.entity.ProcessingJob;
import com.example.Mnemosyne.model.entity.User;
import com.example.Mnemosyne.model.enums.CurrentStep;
import com.example.Mnemosyne.model.enums.DocumentStatus;
import com.example.Mnemosyne.model.enums.JobType;
import com.example.Mnemosyne.service.DocumentService;
import com.example.Mnemosyne.service.ProcessingJobService;
import com.example.Mnemosyne.service.UserService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/api")
public class PageController {

    @Autowired
    private UserService userService;

    @Autowired
    private DocumentService documentService;

    @Autowired
    private ProcessingJobService processingJobService;


    @PreAuthorize("hasRole('USER'")
    @PostMapping("/documents")
    public DocumentResponse uploadDocument(
        @Valid DocumentRequest documentRequest,
        BindingResult result,
        Model model
    ) {
        if (documentService.existsByTenantId(documentRequest.getTenantId())) {
            return new DocumentResponse();
        }

        if (result.hasErrors()) {
            model.addAttribute("error", "Failed to upload document");
        }

        Document document = new Document();
        document.setTenantId(documentRequest.getTenantId());
        document.setOriginalFileName(document.getOriginalFileName());
        document.setFileSize(documentRequest.getFileSize());
        document.setFileType(documentRequest.getFileType());
        document.setStoragePath(document.getStoragePath());
        document.setCreatedAt(LocalDateTime.now());
        document.setDocumentStatus(DocumentStatus.PROCESSING);

        Document savedDocument = documentService.saveDocument(document);

        model.addAttribute("message", "Successfully uploaded document, now processing it...");

        return DocumentResponse.builder()
            .id(savedDocument.getId())
            .originalFilename(savedDocument.getOriginalFileName())
            .fileSize(savedDocument.getFileSize())
            .fileType(savedDocument.getFileType())
            .status(savedDocument.getDocumentStatus())
            .summary("Document uploaded successfully, and is processing...")
            .build();
    }



    @PreAuthorize("hasRole('USER')")
    @GetMapping("/documents")
    public String getDocumentsForUser(
        User user,
        BindingResult result,
        Model model,
        RedirectAttributes redirectAttributes
    ) {
        if (result.hasErrors()) {
            model.addAttribute("error", "Failed to get user documents");
            return "/documents";
        }

        List<Document> documents = documentService.getAllByUserId(user.getId());

        redirectAttributes.addAttribute("documents", documents);
        return "redirect:/documents";
    }


    @PreAuthorize("hasRole('USER')")
    @GetMapping("/documents/{id}/search")
    public String getDocumentMetaData(
        @PathVariable Long id,
        BindingResult result,
        Model model,
        RedirectAttributes redirectAttributes
    ) {
        if (result.hasErrors()) {
            model.addAttribute("error", "Failed to retrieve document metadata");
            return "/documents";
        }

        Document document = documentService.getDocumentById(id);

        return String.format("Tentant-Id: %s, File-Name: %s, File-Size: %s, File-Type: %s", document.getTenantId(), document.getOriginalFileName(), document.getFileSize(), document.getFileType());
    }


    @PreAuthorize("hasRole('USER')")
    @GetMapping("/documents/{id}/content")
    public String getFullDocument(
        @PathVariable Long documentId,
        BindingResult result,
        Model model,
        RedirectAttributes redirectAttributes
    ) {
        if (result.hasErrors()) {
            model.addAttribute("error", "Failed to retrieve document metadata");
            return "/documents";
        }

        Document document = documentService.getDocumentById(documentId);

        redirectAttributes.addAttribute("document", document);
        return "redirect:/document";
    }


    @PreAuthorize("hasRole('USER')")
    @DeleteMapping("/documents/{id}")
    public void deleteDocumentById(
        @PathVariable Long documentId,
        BindingResult result,
        Model model
    ) {
        if (result.hasErrors()) {
            model.addAttribute("error", "Failed to delete document");
        }

        documentService.deleteById(documentId);

        model.addAttribute("message", "successfully deleted document");

    }



    @PreAuthorize("hasRole('USER')")
    @GetMapping("/documents/jobs/{jobId}")
    public String getProcessingJobStatusById(
        @PathVariable Long id,
        BindingResult result,
        Model model
    ) {
        if (result.hasErrors()) {
            model.addAttribute("error", "failed to load processing job");
        }

        Optional<ProcessingJob> optionalProcessingJob = processingJobService.getById(id);
        
        ProcessingJob processingJob = optionalProcessingJob.get();

        JobType jobtype = processingJob.getJobType();
        DocumentStatus status = processingJob.getDocumentStatus();
        Integer progressPercentage = processingJob.getProgressPercentage();
        CurrentStep currentStep = processingJob.getCurrentStep();
        Integer priority = processingJob.getPriority();

        return String.format("Job-Type: %s, Status: %s, Progress: %d, Current-Step: %s, Priority: %d", jobtype, status, progressPercentage, currentStep, priority);
    }


}
    

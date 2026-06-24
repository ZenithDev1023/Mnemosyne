package com.example.Mnemosyne.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.Mnemosyne.model.entity.SearchHistory;
import com.example.Mnemosyne.model.enums.DocumentType;
import com.example.Mnemosyne.service.DocumentChunkService;
import com.example.Mnemosyne.service.DocumentService;
import com.example.Mnemosyne.service.FeedbackService;
import com.example.Mnemosyne.service.SearchHistoryService;
import com.example.Mnemosyne.dto.request.FeedbackRequest;
import com.example.Mnemosyne.model.entity.Document;
import com.example.Mnemosyne.model.entity.DocumentChunk;

@Controller
@RequestMapping("/api")
public class SearchController {


    @Autowired
    private SearchHistoryService searchHistoryService;

    @Autowired
    private DocumentService documentService;

    @Autowired
    private FeedbackService feedbackService;

    @Autowired
    private DocumentChunkService documentChunkService;



    @GetMapping("/documents/{id}")
    public ResponseEntity<String> getDocuments(@PathVariable Long id, BindingResult result, Model model) {

        if (result.hasErrors()) {
            model.addAttribute("error", "Failed to retrive users documents");
        }

        Document document = documentService.getDocumentById(id);

        model.addAttribute("document", document);

        HttpHeaders headers = new HttpHeaders();
        headers.add("documents", "Successfully retrived document for user");

        return ResponseEntity.ok().headers(headers).body("/public");
    }


    @GetMapping("/public")
    public ResponseEntity<String> getPublicDocuments(
        BindingResult result,
        Model model
    ) {
        if (result.hasErrors()) {
            model.addAttribute("error", "Failed to load public documents");
            return ResponseEntity.badRequest().body("/public");
        }

        List<Document> documents = documentService.getAllDocuments();
        
        List<Document> publicDocuments = documents.stream()
            .filter(document -> document.getDocumentType() == DocumentType.PUBLIC)
            .toList();

        if (publicDocuments.size() <= 0) {
            return ResponseEntity.badRequest().body("No public documents found");

        }

        HttpHeaders headers = new HttpHeaders();
        headers.add("documents", "Retrived all public documents");

        model.addAttribute("publicDocuments", publicDocuments);

        return ResponseEntity.ok().headers(headers).body("/public");

    }
    

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/search/{searchId}")
    public SearchHistory getSearchHistoryResult(
        @PathVariable Long id,
        BindingResult result, 
        Model model
    ) {

        if (result.hasErrors()) {
            model.addAttribute("error", "Failed to load search result");
        }

        Optional<SearchHistory> optionalSearchResult = searchHistoryService.getSearchResultById(id);

        SearchHistory searchResult = optionalSearchResult.get();

        model.addAttribute("message", "successfully retrieved search result");
        return searchResult;
    }



    @PreAuthorize("hasRole('USER')")
    @PostMapping("/search/feedback")
    public String submitSearchFeedback(
        FeedbackRequest feedbackRequest,
        BindingResult result,
        RedirectAttributes redirectAttributes
    ) {
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("error", "Failed to submit feedback");
            return "redirect:/";
        }

        feedbackService.saveFeedback(feedbackRequest);
        redirectAttributes.addFlashAttribute("message", "successfully saved feedback");

        return "redirect:api/search";

    }


    @PreAuthorize("hasRole('USER')")
    @GetMapping("/documents/{id}/timeline")
    public String getProcessingTimeline(
        @PathVariable Long id
    ) {
        Optional<DocumentChunk> optionalDocumentChunk = documentChunkService.getDocumentChunkById(id);
        DocumentChunk documentChunk = optionalDocumentChunk.get();

        return String.format("Content: %s, Embedding: %s, Token-Count: %d, Start-Pos: %d, End-Pos: %s", documentChunk.getContent(), documentChunk.getEmbedding(), documentChunk.getTokenCount(), documentChunk.getStartPosition(), documentChunk.getEndPosition());
    }
    
}

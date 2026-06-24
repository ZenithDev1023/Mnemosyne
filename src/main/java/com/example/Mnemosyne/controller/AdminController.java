package com.example.Mnemosyne.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.Mnemosyne.dto.update.DocumentUpdate;
import com.example.Mnemosyne.model.entity.Document;
import com.example.Mnemosyne.service.DocumentService;

import jakarta.validation.Valid;


@Controller
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private DocumentService documentService;


    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/documents/reprocess/{docId}")
    public Document reprocessDocument(
        @PathVariable Long id,
        BindingResult result,
        Model model,
        @Valid DocumentUpdate documentUpdate
    ) {
        if (result.hasErrors()) {
            model.addAttribute("error", "Failed to reprocess document");
        }

        return documentService.reprocessDocument(documentUpdate);
    }


    
}

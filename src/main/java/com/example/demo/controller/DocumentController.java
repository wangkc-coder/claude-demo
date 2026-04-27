package com.example.demo.controller;

import com.example.demo.entity.Document;
import com.example.demo.service.DocumentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/documents")
public class DocumentController {
    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    @GetMapping
    public List<Document> list() {
        return documentService.listAll();
    }

    @GetMapping("/{id}")
    public Document get(@PathVariable Long id) {
        return documentService.getById(id);
    }

    @PostMapping
    public Document create(@RequestParam String title,
                           @RequestParam String content,
                           @RequestParam String author) {
        return documentService.create(title, content, author);
    }

    @PutMapping("/{id}")
    public Document update(@PathVariable Long id,
                           @RequestParam String title,
                           @RequestParam String content,
                           @RequestParam String author) {
        return documentService.update(id, title, content, author);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        documentService.delete(id);
        return "ok";
    }
}

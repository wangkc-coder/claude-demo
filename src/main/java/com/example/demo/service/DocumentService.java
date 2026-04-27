package com.example.demo.service;

import com.example.demo.entity.Document;
import com.example.demo.mapper.DocumentMapper;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DocumentService {
    private final DocumentMapper documentMapper;

    public DocumentService(DocumentMapper documentMapper) {
        this.documentMapper = documentMapper;
    }

    public List<Document> listAll() {
        return documentMapper.findAll();
    }

    public Document getById(Long id) {
        return documentMapper.findById(id);
    }

    public Document create(String title, String content, String author) {
        Document doc = new Document();
        doc.setTitle(title);
        doc.setContent(content);
        doc.setAuthor(author);
        documentMapper.insert(doc);
        return doc;
    }

    public Document update(Long id, String title, String content, String author) {
        Document doc = new Document();
        doc.setId(id);
        doc.setTitle(title);
        doc.setContent(content);
        doc.setAuthor(author);
        documentMapper.update(doc);
        return doc;
    }

    public void delete(Long id) {
        documentMapper.delete(id);
    }
}

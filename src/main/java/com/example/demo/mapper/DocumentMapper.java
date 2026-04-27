package com.example.demo.mapper;

import com.example.demo.entity.Document;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface DocumentMapper {
    List<Document> findAll();
    Document findById(Long id);
    int insert(Document document);
    int update(Document document);
    int delete(Long id);
}

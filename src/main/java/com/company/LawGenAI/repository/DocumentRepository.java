package com.company.LawGenAI.repository;

import com.company.LawGenAI.entities.Document;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentRepository extends JpaRepository<Document,Long> {
}

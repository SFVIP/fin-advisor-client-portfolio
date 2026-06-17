package com.finadvisor.portfolio.repository;

import com.finadvisor.portfolio.document.AdvisorNoteDocument;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AdvisorNoteRepository extends MongoRepository<AdvisorNoteDocument, String> {

    List<AdvisorNoteDocument> findTop5ByClientIdOrderByCreatedAtDesc(Long clientId);
    
    void deleteByIdAndClientId(Long id, Long clientId);
}


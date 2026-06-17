package com.finadvisor.portfolio.service;

import com.finadvisor.portfolio.document.AdvisorNoteDocument;
import com.finadvisor.portfolio.dto.AdvisorNoteRequest;
import com.finadvisor.portfolio.dto.AdvisorNoteResponse;
import com.finadvisor.portfolio.entity.Client;
import com.finadvisor.portfolio.entity.Portfolio;
import com.finadvisor.portfolio.entity.PortfolioHolding;
import com.finadvisor.portfolio.repository.AdvisorNoteRepository;
import java.time.Instant;
import java.util.List;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AdvisorNoteService {

    private final AdvisorNoteRepository advisorNoteRepository;

    public List<AdvisorNoteResponse> getLatestNotes(Long clientId) {
        return advisorNoteRepository.findTop5ByClientIdOrderByCreatedAtDesc(clientId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public AdvisorNoteResponse addNote(Long clientId, AdvisorNoteRequest request) {
        AdvisorNoteDocument note = new AdvisorNoteDocument(null, clientId, request.content(), Instant.now());
        return toResponse(advisorNoteRepository.save(note));
    }
    
    @Transactional
    public void deleteClientNote(Long id, Long clientId) {
        advisorNoteRepository.deleteByIdAndClientId(id, clientId);
    }

    private AdvisorNoteResponse toResponse(AdvisorNoteDocument note) {
        return new AdvisorNoteResponse(note.getId(), note.getClientId(), note.getContent(), note.getCreatedAt());
    }
}


package com.finadvisor.portfolio.controller;

import com.finadvisor.portfolio.dto.AdvisorNoteRequest;
import com.finadvisor.portfolio.dto.AdvisorNoteResponse;
import com.finadvisor.portfolio.dto.ClientDetailResponse;
import com.finadvisor.portfolio.dto.ClientRequest;
import com.finadvisor.portfolio.dto.ClientSummaryResponse;
import com.finadvisor.portfolio.dto.HoldingRequest;
import com.finadvisor.portfolio.dto.HoldingResponse;
import com.finadvisor.portfolio.service.AdvisorNoteService;
import com.finadvisor.portfolio.service.ClientService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;

import java.net.http.HttpResponse;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/clients")
@AllArgsConstructor
public class ClientController {

    private final ClientService clientService;
    private final AdvisorNoteService advisorNoteService;

    @GetMapping
    public List<ClientSummaryResponse> listClients() {
        return clientService.listClients();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClientDetailResponse createClient(@Valid @RequestBody ClientRequest request) {
        return clientService.createClient(request);
    }

    @GetMapping("/{id}")
    public ClientDetailResponse getClient(@PathVariable Long id) {
        return clientService.getClient(id);
    }

    @PutMapping("/{id}")
    public ClientDetailResponse updateClient(@PathVariable Long id, @Valid @RequestBody ClientRequest request) {
        return clientService.updateClient(id, request);
    }

    @PostMapping("/{id}/holdings")
    @ResponseStatus(HttpStatus.CREATED)
    public HoldingResponse addHolding(@PathVariable Long id, @Valid @RequestBody HoldingRequest request) {
        return clientService.addHolding(id, request);
    }
    
    @DeleteMapping("/{id}/holdings/{holdingId}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<Void> deleteClient(@PathVariable @NotNull Long id, @PathVariable @NotNull Long holdingId) {
        clientService.deleteClientHolding(id, holdingId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/notes")
    public List<AdvisorNoteResponse> listNotes(@PathVariable Long id) {
        return advisorNoteService.getLatestNotes(id);
    }

    @PostMapping("/{id}/notes")
    @ResponseStatus(HttpStatus.CREATED)
    public AdvisorNoteResponse addNote(@PathVariable Long id, @Valid @RequestBody AdvisorNoteRequest request) {
        clientService.ensureClientExists(id);
        return advisorNoteService.addNote(id, request);
    }
    
    @DeleteMapping("/{id}/notes/{noteId}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<Void> deleteNote(@PathVariable @NotNull Long id, @PathVariable @NotNull Long noteId) {
        advisorNoteService.deleteClientNote(id, noteId);
        return ResponseEntity.noContent().build();
    }
}


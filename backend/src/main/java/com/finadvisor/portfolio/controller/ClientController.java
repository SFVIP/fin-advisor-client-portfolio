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
import java.util.List;
import org.springframework.http.HttpStatus;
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
public class ClientController {

    private final ClientService clientService;
    private final AdvisorNoteService advisorNoteService;

    public ClientController(ClientService clientService, AdvisorNoteService advisorNoteService) {
        this.clientService = clientService;
        this.advisorNoteService = advisorNoteService;
    }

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
}


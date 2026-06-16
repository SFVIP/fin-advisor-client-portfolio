package com.finadvisor.portfolio.dto;

import java.time.Instant;

public record AdvisorNoteResponse(
        String id,
        Long clientId,
        String content,
        Instant createdAt
) {
}


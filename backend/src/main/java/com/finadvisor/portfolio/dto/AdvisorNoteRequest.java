package com.finadvisor.portfolio.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AdvisorNoteRequest(
        @NotBlank @Size(max = 1000) String content
) {
}


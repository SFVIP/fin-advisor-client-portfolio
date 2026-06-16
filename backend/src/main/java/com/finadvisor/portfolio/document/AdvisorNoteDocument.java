package com.finadvisor.portfolio.document;

import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "advisor_notes")
public class AdvisorNoteDocument {

    @Id
    private String id;

    @Indexed
    private Long clientId;

    private String content;

    private Instant createdAt;
}

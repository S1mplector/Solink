package com.solink.poetry.application.usecase;

import com.solink.poetry.application.ports.PoemRepository;
import com.solink.poetry.domain.model.Poem;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class UpdatePoem {
    private final PoemRepository repository;

    public UpdatePoem(PoemRepository repository) {
        this.repository = Objects.requireNonNull(repository);
    }

    public Poem execute(UUID id, String title, String body, List<String> tags) {
        Poem existing = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Poem not found: " + id));
        existing.setTitle(title);
        existing.setBody(body);
        existing.setTags(tags);
        return repository.save(existing);
    }
}

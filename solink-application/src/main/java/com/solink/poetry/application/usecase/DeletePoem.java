package com.solink.poetry.application.usecase;

import com.solink.poetry.application.ports.PoemRepository;

import java.util.Objects;
import java.util.UUID;

public class DeletePoem {
    private final PoemRepository repository;

    public DeletePoem(PoemRepository repository) {
        this.repository = Objects.requireNonNull(repository);
    }

    public void execute(UUID id) {
        repository.deleteById(id);
    }
}

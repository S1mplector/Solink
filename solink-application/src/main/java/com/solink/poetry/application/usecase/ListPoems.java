package com.solink.poetry.application.usecase;

import com.solink.poetry.application.ports.PoemRepository;
import com.solink.poetry.domain.model.Poem;

import java.util.List;
import java.util.Objects;

public class ListPoems {
    private final PoemRepository repository;

    public ListPoems(PoemRepository repository) {
        this.repository = Objects.requireNonNull(repository);
    }

    public List<Poem> execute() {
        return repository.findAll();
    }
}

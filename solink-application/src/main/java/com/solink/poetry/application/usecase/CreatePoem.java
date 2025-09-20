package com.solink.poetry.application.usecase;

import com.solink.poetry.application.ports.PoemRepository;
import com.solink.poetry.domain.model.Poem;

import java.util.List;
import java.util.Objects;

public class CreatePoem {
    private final PoemRepository repository;

    public CreatePoem(PoemRepository repository) {
        this.repository = Objects.requireNonNull(repository);
    }

    public Poem execute(String title, String body, List<String> tags) {
        Poem poem = Poem.newPoem(title, body, tags);
        return repository.save(poem);
    }
}

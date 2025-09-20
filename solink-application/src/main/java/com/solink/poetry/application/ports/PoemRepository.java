package com.solink.poetry.application.ports;

import com.solink.poetry.domain.model.Poem;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PoemRepository {
    Poem save(Poem poem);
    Optional<Poem> findById(UUID id);
    List<Poem> findAll();
    void deleteById(UUID id);
}

package com.solink.poetry.infrastructure.repo;

import com.solink.poetry.application.ports.PoemRepository;
import com.solink.poetry.domain.model.Poem;

import java.util.*;

public class InMemoryPoemRepository implements PoemRepository {
    private final Map<UUID, Poem> store = new LinkedHashMap<>();

    @Override
    public Poem save(Poem poem) {
        store.put(poem.getId(), poem);
        return poem;
    }

    @Override
    public Optional<Poem> findById(UUID id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Poem> findAll() {
        return List.copyOf(store.values());
    }

    @Override
    public void deleteById(UUID id) {
        store.remove(id);
    }
}

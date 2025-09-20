package com.solink.poetry.infrastructure.repo;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.solink.poetry.application.ports.PoemRepository;
import com.solink.poetry.domain.model.Poem;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

public class FilePoemRepository implements PoemRepository {
    private final Path file;
    private final ObjectMapper mapper = new ObjectMapper();

    public FilePoemRepository(Path file) {
        this.file = Objects.requireNonNull(file);
        try {
            Files.createDirectories(file.getParent());
            if (Files.notExists(file)) {
                saveAllInternal(new ArrayList<>());
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to initialize storage: " + file, e);
        }
    }

    @Override
    public synchronized Poem save(Poem poem) {
        List<PersistedPoem> all = loadAllInternal();
        // replace if exists
        all = all.stream()
                .filter(p -> !p.id.equals(poem.getId()))
                .collect(Collectors.toCollection(ArrayList::new));
        all.add(PersistedPoem.fromDomain(poem));
        saveAllInternal(all);
        return poem;
    }

    @Override
    public synchronized Optional<Poem> findById(UUID id) {
        return loadAllInternal().stream()
                .filter(p -> p.id.equals(id))
                .findFirst()
                .map(PersistedPoem::toDomain);
    }

    @Override
    public synchronized List<Poem> findAll() {
        return loadAllInternal().stream()
                .sorted(Comparator.comparing(p -> p.title.toLowerCase()))
                .map(PersistedPoem::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public synchronized void deleteById(UUID id) {
        List<PersistedPoem> all = loadAllInternal();
        boolean changed = all.removeIf(p -> p.id.equals(id));
        if (changed) {
            saveAllInternal(all);
        }
    }

    private List<PersistedPoem> loadAllInternal() {
        try {
            if (Files.size(file) == 0) return new ArrayList<>();
            return mapper.readValue(Files.readAllBytes(file), new TypeReference<>(){});
        } catch (IOException e) {
            throw new RuntimeException("Failed to read poems from " + file, e);
        }
    }

    private void saveAllInternal(List<PersistedPoem> poems) {
        try {
            byte[] bytes = mapper.writerWithDefaultPrettyPrinter().writeValueAsBytes(poems);
            Files.writeString(file, new String(bytes));
        } catch (IOException e) {
            throw new RuntimeException("Failed to write poems to " + file, e);
        }
    }

    // Persistence DTO kept private to infrastructure
    static class PersistedPoem {
        public UUID id;
        public String title;
        public String body;
        public List<String> tags;

        public PersistedPoem() {}

        static PersistedPoem fromDomain(Poem p) {
            PersistedPoem pp = new PersistedPoem();
            pp.id = p.getId();
            pp.title = p.getTitle();
            pp.body = p.getBody();
            pp.tags = p.getTags();
            return pp;
        }

        Poem toDomain() {
            return new Poem(id, title, body, tags);
        }
    }
}

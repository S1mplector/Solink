package com.solink.poetry.domain.model;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class Poem {
    private final UUID id;
    private String title;
    private String body;
    private List<String> tags;

    public Poem(UUID id, String title, String body, List<String> tags) {
        this.id = Objects.requireNonNull(id, "id");
        this.title = Objects.requireNonNull(title, "title");
        this.body = Objects.requireNonNull(body, "body");
        this.tags = tags == null ? List.of() : List.copyOf(tags);
    }

    public static Poem newPoem(String title, String body, List<String> tags) {
        return new Poem(UUID.randomUUID(), title, body, tags);
    }

    public UUID getId() { return id; }
    public String getTitle() { return title; }
    public String getBody() { return body; }
    public List<String> getTags() { return tags; }

    public void setTitle(String title) { this.title = Objects.requireNonNull(title); }
    public void setBody(String body) { this.body = Objects.requireNonNull(body); }
    public void setTags(List<String> tags) { this.tags = tags == null ? List.of() : List.copyOf(tags); }
}

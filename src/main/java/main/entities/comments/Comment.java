package main.entities.comments;

import lombok.Getter;

import java.time.LocalDate;

@Getter
public class Comment {
    private final String author;
    private final String content;
    private final LocalDate createdAt;

    public Comment(String author, String content, LocalDate createdAt) {
        this.author = author;
        this.content = content;
        this.createdAt = createdAt;
    }
}

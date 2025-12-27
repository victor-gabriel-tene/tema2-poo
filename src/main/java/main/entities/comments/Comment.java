package main.entities.comments;

import lombok.Getter;

import java.time.LocalDate;

@Getter
public class Comment {
    private String author;
    private String content;
    private LocalDate createdAt;
}

package com.example.NotesService.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.stereotype.Component;

@Component
public class NotesRequest {

    @NotBlank(message = "Title for the notes should not be blank")
    @Size(min = 2, max = 20)
    private String title;

    @NotBlank(message = "Content for the notes should not be blank")
    @Size(min = 5, max = 100)
    private String content;

    public NotesRequest() {
    }

    public NotesRequest(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}


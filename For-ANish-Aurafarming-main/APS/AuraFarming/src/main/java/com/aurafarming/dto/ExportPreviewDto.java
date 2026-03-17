package com.aurafarming.dto;

public class ExportPreviewDto {
    private final String title;
    private final String content;

    public ExportPreviewDto(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }
}

package org.example.dto;

import lombok.Data;

@Data
public class PostDto {
    private String title;
    private String slug;
    private String content;
    private String author;
}

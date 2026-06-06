package com.example.recruit.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class News {

    private Long id;
    private String date;
    private String category;
    private String title;
    private String text;
    private String image;
    private String link;
}
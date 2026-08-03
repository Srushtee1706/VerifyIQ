package com.example.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BookmarkResponse {

    private Long id;

    private Long newsId;

    private String title;

    private String verdict;

    private Double credibilityScore;

}
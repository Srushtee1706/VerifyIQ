package com.example.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class NewsResponse {
    private Long id;

    private String title;

    private String content;

    private Double credibilityScore;

    private String verdict;

    private LocalDateTime createdAt;
}

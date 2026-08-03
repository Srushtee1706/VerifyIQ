package com.example.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class SourceVerificationResult {

    private double score;

    private boolean found;

    private List<GNewsArticle> matchedArticles;

}
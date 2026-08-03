package com.example.dto;

import lombok.Data;

import java.util.List;

@Data
public class GNewsResponse {

    private int totalArticles;

    private List<GNewsArticle> articles;

}
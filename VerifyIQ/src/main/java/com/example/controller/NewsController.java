package com.example.controller;

import com.example.dto.NewsRequest;
import com.example.dto.NewsResponse;
import com.example.service.NewsService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/news")
public class NewsController {

    private final NewsService newsService;

    public NewsController(NewsService newsService) {
        this.newsService = newsService;
    }

    @PostMapping("/verify")
    public NewsResponse verifyNews(
            @Valid @RequestBody NewsRequest request) {

        return newsService.verifyNews(request);
    }

    @GetMapping("/history")
    public List<NewsResponse> getHistory() {

        return newsService.getHistory();
    }

    @GetMapping("/{id}")
    public NewsResponse getNewsById(
            @PathVariable Long id) {

        return newsService.getNewsById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteNews(
            @PathVariable Long id) {

        newsService.deleteNews(id);

        return "News deleted successfully.";
    }

}
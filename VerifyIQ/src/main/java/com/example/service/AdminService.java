package com.example.service;

import com.example.Entity.News;
import com.example.Entity.User;
import com.example.repository.NewsRepository;
import com.example.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AdminService {

    private final UserRepository userRepository;
    private final NewsRepository newsRepository;

    public AdminService(UserRepository userRepository,
                        NewsRepository newsRepository) {

        this.userRepository = userRepository;
        this.newsRepository = newsRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public List<News> getAllNews() {
        return newsRepository.findAll();
    }

    public void deleteNews(Long id) {
        newsRepository.deleteById(id);
    }

    public Map<String, Object> getDashboardStats() {

        Map<String, Object> stats = new HashMap<>();

        long totalUsers = userRepository.count();

        long totalNews = newsRepository.count();

        long fakeNews = newsRepository.findAll()
                .stream()
                .filter(news -> "Fake".equalsIgnoreCase(news.getVerdict()))
                .count();

        long realNews = totalNews - fakeNews;

        stats.put("totalUsers", totalUsers);
        stats.put("totalNews", totalNews);
        stats.put("fakeNews", fakeNews);
        stats.put("realNews", realNews);

        return stats;
    }
}
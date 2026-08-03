package com.example.controller;

import com.example.Entity.News;
import com.example.Entity.User;
import com.example.service.AdminService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return adminService.getAllUsers();
    }

    @GetMapping("/news")
    public List<News> getAllNews() {
        return adminService.getAllNews();
    }

    @DeleteMapping("/news/{id}")
    public String deleteNews(@PathVariable Long id) {

        adminService.deleteNews(id);

        return "News deleted successfully.";
    }

    @GetMapping("/dashboard")
    public Map<String, Object> dashboard() {

        return adminService.getDashboardStats();
    }
}
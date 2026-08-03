package com.example.repository;

import com.example.Entity.News;
import com.example.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface NewsRepository extends JpaRepository<News, Long> {

    List<News> findByUserOrderByCreatedAtDesc(User user);

    Optional<News> findByIdAndUser(Long id, User user);
}
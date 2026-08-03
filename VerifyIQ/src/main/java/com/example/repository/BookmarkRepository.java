package com.example.repository;

import com.example.Entity.Bookmark;
import com.example.Entity.News;
import com.example.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookmarkRepository extends JpaRepository<Bookmark, Long> {

    List<Bookmark> findByUser(User user);

    Optional<Bookmark> findByUserAndNews(User user, News news);

}
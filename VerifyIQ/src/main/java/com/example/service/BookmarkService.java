package com.example.service;

import com.example.Entity.Bookmark;
import com.example.Entity.News;
import com.example.Entity.User;
import com.example.dto.BookmarkResponse;
import com.example.repository.BookmarkRepository;
import com.example.repository.NewsRepository;
import com.example.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookmarkService {

    private final BookmarkRepository bookmarkRepository;
    private final UserRepository userRepository;
    private final NewsRepository newsRepository;

    public BookmarkService(
            BookmarkRepository bookmarkRepository,
            UserRepository userRepository,
            NewsRepository newsRepository) {

        this.bookmarkRepository = bookmarkRepository;
        this.userRepository = userRepository;
        this.newsRepository = newsRepository;
    }

    private User getCurrentUser() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        return userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public String addBookmark(Long newsId) {

        User user = getCurrentUser();

        News news = newsRepository.findById(newsId)
                .orElseThrow(() -> new RuntimeException("News not found"));

        if (bookmarkRepository.findByUserAndNews(user, news).isPresent()) {
            return "Already bookmarked";
        }

        Bookmark bookmark = new Bookmark();

        bookmark.setUser(user);
        bookmark.setNews(news);

        bookmarkRepository.save(bookmark);

        return "Bookmark added successfully";
    }

    public List<BookmarkResponse> getBookmarks() {

        User user = getCurrentUser();

        return bookmarkRepository.findByUser(user)
                .stream()
                .map(bookmark -> new BookmarkResponse(
                        bookmark.getId(),
                        bookmark.getNews().getId(),
                        bookmark.getNews().getTitle(),
                        bookmark.getNews().getVerdict(),
                        bookmark.getNews().getCredibilityScore()
                ))
                .toList();
    }

    public void deleteBookmark(Long id) {

        bookmarkRepository.deleteById(id);
    }
}
package com.example.controller;

import com.example.dto.BookmarkResponse;
import com.example.service.BookmarkService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookmark")
public class BookmarkController {

    private final BookmarkService bookmarkService;

    public BookmarkController(BookmarkService bookmarkService) {
        this.bookmarkService = bookmarkService;
    }

    @PostMapping("/{newsId}")
    public String addBookmark(@PathVariable Long newsId) {

        return bookmarkService.addBookmark(newsId);
    }

    @GetMapping
    public List<BookmarkResponse> getBookmarks() {

        return bookmarkService.getBookmarks();
    }

    @DeleteMapping("/{id}")
    public String deleteBookmark(@PathVariable Long id) {

        bookmarkService.deleteBookmark(id);

        return "Bookmark removed successfully";
    }
}
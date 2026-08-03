package com.example.service;

import com.example.Entity.News;
import com.example.Entity.User;
import com.example.dto.AiVerificationResult;
import com.example.dto.NewsRequest;
import com.example.dto.NewsResponse;
import com.example.dto.SourceVerificationResult;
import com.example.repository.NewsRepository;
import com.example.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NewsService {

    private final NewsRepository newsRepository;
    private final UserRepository userRepository;
    private final RuleEngineService ruleEngineService;
    private final SourceVerificationService sourceVerificationService;
    private final AiVerificationService aiVerificationService;
    private final ScoreAggregatorService scoreAggregatorService;

    public NewsService(
            NewsRepository newsRepository,
            UserRepository userRepository,
            RuleEngineService ruleEngineService,
            SourceVerificationService sourceVerificationService,
            AiVerificationService aiVerificationService,
            ScoreAggregatorService scoreAggregatorService) {

        this.newsRepository = newsRepository;
        this.userRepository = userRepository;
        this.ruleEngineService = ruleEngineService;
        this.sourceVerificationService = sourceVerificationService;
        this.aiVerificationService = aiVerificationService;
        this.scoreAggregatorService = scoreAggregatorService;
    }

    // ======================================================
    // Verify News
    // ======================================================
    public NewsResponse verifyNews(NewsRequest request) {

        // Get Logged-in User
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        // -----------------------------
        // Rule Engine
        // -----------------------------
        double ruleScore = ruleEngineService.calculateScore(
                request.getTitle(),
                request.getContent());

        System.out.println("\n========== RULE ENGINE ==========");
        System.out.println("Rule Score = " + ruleScore);

        // -----------------------------
        // Trusted Source Verification
        // -----------------------------
        SourceVerificationResult sourceResult =
                sourceVerificationService.verify(
                        request.getTitle(),
                        request.getContent());

        System.out.println("\n========== SOURCE ==========");
        System.out.println("Source Score = " + sourceResult.getScore());
        System.out.println("Found = " + sourceResult.isFound());
        System.out.println("Articles = "
                + sourceResult.getMatchedArticles().size());

        // -----------------------------
        // Gemini AI Verification
        // -----------------------------
        AiVerificationResult aiResult =
                aiVerificationService.verify(
                        request.getTitle(),
                        request.getContent(),
                        sourceResult.getMatchedArticles());

        double aiScore = aiResult.getSimilarity();

        System.out.println("\n========== AI ==========");
        System.out.println("AI Score = " + aiScore);
        System.out.println("Reason = " + aiResult.getReason());

        // -----------------------------
        // Final Score
        // -----------------------------
        double finalScore =
                scoreAggregatorService.calculateFinalScore(
                        ruleScore,
                        sourceResult.getScore(),
                        aiScore);

        System.out.println("\n========== FINAL ==========");
        System.out.println("Final Score = " + finalScore);

        String verdict =
                scoreAggregatorService.getVerdict(finalScore);

        System.out.println("Verdict = " + verdict);

        // -----------------------------
        // Save News
        // -----------------------------
        News news = new News();

        news.setTitle(request.getTitle());
        news.setContent(request.getContent());
        news.setCredibilityScore(finalScore);
        news.setVerdict(verdict);
        news.setAiReason(aiResult.getReason());
        news.setCreatedAt(LocalDateTime.now());
        news.setUser(user);

        News savedNews = newsRepository.save(news);

        // -----------------------------
        // Return Response
        // -----------------------------
        return new NewsResponse(
                savedNews.getId(),
                savedNews.getTitle(),
                savedNews.getContent(),
                savedNews.getCredibilityScore(),
                savedNews.getVerdict(),
                savedNews.getCreatedAt()
        );
    }

    // ======================================================
    // Get User History
    // ======================================================
    public List<NewsResponse> getHistory() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        List<News> newsList =
                newsRepository.findByUserOrderByCreatedAtDesc(user);

        return newsList.stream()
                .map(news -> new NewsResponse(
                        news.getId(),
                        news.getTitle(),
                        news.getContent(),
                        news.getCredibilityScore(),
                        news.getVerdict(),
                        news.getCreatedAt()
                ))
                .toList();
    }

    // ======================================================
    // Get News By Id
    // ======================================================
    public NewsResponse getNewsById(Long id) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        News news = newsRepository.findByIdAndUser(id, user)
                .orElseThrow(() ->
                        new RuntimeException("News not found"));

        return new NewsResponse(
                news.getId(),
                news.getTitle(),
                news.getContent(),
                news.getCredibilityScore(),
                news.getVerdict(),
                news.getCreatedAt()
        );
    }

    // ======================================================
    // Delete News
    // ======================================================
    public void deleteNews(Long id) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        News news = newsRepository.findByIdAndUser(id, user)
                .orElseThrow(() ->
                        new RuntimeException("News not found"));

        newsRepository.delete(news);
    }
}
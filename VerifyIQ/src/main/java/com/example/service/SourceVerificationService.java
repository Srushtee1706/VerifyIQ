package com.example.service;

import com.example.dto.GNewsArticle;
import com.example.dto.GNewsResponse;
import com.example.dto.SourceVerificationResult;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Service
public class SourceVerificationService {

    private final RestTemplate restTemplate;

    @Value("${gnews.api.key}")
    private String apiKey;

    @Value("${gnews.api.url}")
    private String apiUrl;

    public SourceVerificationService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public SourceVerificationResult verify(String title, String content) {

        try {

            // Clean special characters that GNews doesn't like
            String cleanTitle = title
                    .replace("'", " ")
                    .replace("\"", " ")
                    .replace(":", " ")
                    .replace("-", " ");

            // Use only first 40 characters
            String searchText = cleanTitle;

            if (searchText.length() > 40) {
                searchText = searchText.substring(0, 40);
            }

            String query = URLEncoder.encode(searchText, StandardCharsets.UTF_8);

            String url = apiUrl
                    + "?q=" + query
                    + "&lang=en"
                    + "&max=5"
                    + "&token=" + apiKey;

            System.out.println("\n========== GNEWS REQUEST ==========");
            System.out.println(url);

            GNewsResponse response =
                    restTemplate.getForObject(url, GNewsResponse.class);

            System.out.println("========== GNEWS RESPONSE ==========");

            if (response == null) {

                System.out.println("Response is NULL");

            } else {

                System.out.println("Total Articles = " + response.getTotalArticles());

                if (response.getArticles() != null) {

                    System.out.println("Articles Found = "
                            + response.getArticles().size());

                    for (GNewsArticle article : response.getArticles()) {
                        System.out.println("-----------------------------");
                        System.out.println(article.getTitle());
                    }

                } else {

                    System.out.println("Articles list is NULL");

                }
            }

            List<GNewsArticle> matchedArticles = new ArrayList<>();

            double score = 0;

            if (response != null
                    && response.getArticles() != null
                    && !response.getArticles().isEmpty()) {

                matchedArticles.addAll(response.getArticles());

                score = Math.min(matchedArticles.size() * 20, 50);

                System.out.println("Source Score = " + score);

                return new SourceVerificationResult(
                        score,
                        true,
                        matchedArticles
                );
            }

            System.out.println("No trusted articles found.");

            return new SourceVerificationResult(
                    0,
                    false,
                    matchedArticles
            );

        } catch (Exception e) {

            e.printStackTrace();

            return new SourceVerificationResult(
                    0,
                    false,
                    new ArrayList<>()
            );
        }
    }
}
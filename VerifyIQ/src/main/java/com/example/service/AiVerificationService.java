package com.example.service;

import com.example.dto.AiVerificationResult;
import com.example.dto.GNewsArticle;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class AiVerificationService {

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.api.url}")
    private String apiUrl;

    public AiVerificationService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public AiVerificationResult verify(
            String title,
            String content,
            List<GNewsArticle> articles) {

        try {

            String prompt = buildPrompt(title, content, articles);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("x-goog-api-key", apiKey);

            Map<String, Object> part = new HashMap<>();
            part.put("text", prompt);

            Map<String, Object> contentMap = new HashMap<>();
            contentMap.put("parts", List.of(part));

            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("contents", List.of(contentMap));

            HttpEntity<Map<String, Object>> entity =
                    new HttpEntity<>(requestBody, headers);

            System.out.println("========== GEMINI REQUEST ==========");
            System.out.println(prompt);
            System.out.println("====================================");

            ResponseEntity<String> response =
                    restTemplate.exchange(
                            apiUrl,
                            HttpMethod.POST,
                            entity,
                            String.class
                    );

            System.out.println("========== GEMINI RESPONSE ==========");
            System.out.println(response.getBody());
            System.out.println("=====================================");

            return parseResponse(response.getBody());

        } catch (Exception e) {

            e.printStackTrace();

            return new AiVerificationResult(
                    0,
                    "Gemini API Error : " + e.getMessage()
            );
        }
    }

    private String buildPrompt(
            String title,
            String content,
            List<GNewsArticle> articles) {

        StringBuilder prompt = new StringBuilder();

        prompt.append("""
You are an AI News Verification Assistant.

Compare the submitted news with the trusted news articles.

Return ONLY in the format below.

Similarity: 95

Reason:
Explain why.

Do not return JSON.
Do not return markdown.
Do not return code blocks.

User Submitted News

""");

        prompt.append("Title: ")
                .append(title)
                .append("\n\n");

        prompt.append("Content: ")
                .append(content)
                .append("\n\n");

        prompt.append("Trusted Articles\n\n");

        int index = 1;

        for (GNewsArticle article : articles) {

            prompt.append("Article ")
                    .append(index++)
                    .append("\n");

            prompt.append("Title: ")
                    .append(article.getTitle())
                    .append("\n");

            prompt.append("Description: ")
                    .append(article.getDescription())
                    .append("\n\n");
        }

        return prompt.toString();
    }

    private AiVerificationResult parseResponse(String responseBody) {

        try {

            JsonNode root = objectMapper.readTree(responseBody);

            JsonNode textNode = root.path("candidates")
                    .get(0)
                    .path("content")
                    .path("parts")
                    .get(0)
                    .path("text");

            if (textNode.isMissingNode()) {

                return new AiVerificationResult(
                        0,
                        "No response received from Gemini."
                );
            }

            String responseText = textNode.asText();

            System.out.println("========== GEMINI TEXT ==========");
            System.out.println(responseText);
            System.out.println("=================================");

            double similarity = extractSimilarity(responseText);
            String reason = extractReason(responseText);

            return new AiVerificationResult(
                    similarity,
                    reason
            );

        } catch (Exception e) {

            e.printStackTrace();

            return new AiVerificationResult(
                    0,
                    "Failed to parse Gemini response."
            );
        }
    }

    private double extractSimilarity(String response) {

        try {

            Pattern pattern = Pattern.compile("(\\d{1,3})");
            Matcher matcher = pattern.matcher(response);

            if (matcher.find()) {
                return Double.parseDouble(matcher.group(1));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    private String extractReason(String response) {

        try {

            int index = response.toLowerCase().indexOf("reason");

            if (index == -1) {
                return response;
            }

            return response.substring(index + 6).trim();

        } catch (Exception e) {

            return "No reason available.";
        }
    }
}
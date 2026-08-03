package com.example.service;

import org.springframework.stereotype.Service;

import java.util.regex.Pattern;

@Service
public class RuleEngineService {

    // Trusted organizations
    private static final String[] TRUSTED_ORGANIZATIONS = {
            "ISRO", "NASA", "WHO", "UN", "UNICEF", "DRDO",
            "FBI", "CBI", "Supreme Court", "Election Commission"
    };

    // Clickbait words
    private static final String[] CLICKBAIT_WORDS = {
            "BREAKING",
            "SHOCKING",
            "100% TRUE",
            "MUST WATCH",
            "VIRAL",
            "EXCLUSIVE",
            "UNBELIEVABLE",
            "OMG"
    };

    // Common locations
    private static final String[] LOCATIONS = {
            "India", "Delhi", "Mumbai", "Pune", "Hyderabad",
            "Bengaluru", "Chennai", "Kolkata", "London",
            "New York", "Washington", "Tokyo", "China"
    };

    public double calculateScore(String title, String content) {

        double score = 50.0;

        String fullText = (title + " " + content).toUpperCase();

        // Rule 1 : Good title length
        if (title.length() >= 15) {
            score += 5;
        }

        // Rule 2 : Good content length
        if (content.length() >= 100) {
            score += 10;
        }

        // Rule 3 : Contains date
        if (containsDate(content)) {
            score += 10;
        }

        // Rule 4 : Contains trusted organization
        for (String org : TRUSTED_ORGANIZATIONS) {
            if (fullText.contains(org.toUpperCase())) {
                score += 10;
                break;
            }
        }

        // Rule 5 : Contains location
        for (String location : LOCATIONS) {
            if (fullText.contains(location.toUpperCase())) {
                score += 5;
                break;
            }
        }

        // Rule 6 : Clickbait detection
        for (String word : CLICKBAIT_WORDS) {
            if (fullText.contains(word.toUpperCase())) {
                score -= 10;
            }
        }

        // Rule 7 : Too many exclamation marks
        if (countOccurrences(content, '!') > 5) {
            score -= 10;
        }

        // Rule 8 : ALL CAPS title
        if (title.equals(title.toUpperCase()) && title.length() > 10) {
            score -= 10;
        }

        // Keep score between 0 and 100
        if (score > 100) {
            score = 100;
        }

        if (score < 0) {
            score = 0;
        }
        System.out.print(score);
        return score;
    }
    
    

    // ---------------- Helper Methods ----------------

    private boolean containsDate(String text) {

        String regex =
                "\\b\\d{1,2}[/-]\\d{1,2}[/-]\\d{2,4}\\b"
                        + "|\\b(January|February|March|April|May|June|July|August|September|October|November|December)\\b";

        return Pattern.compile(regex, Pattern.CASE_INSENSITIVE)
                .matcher(text)
                .find();
    }

    private int countOccurrences(String text, char character) {

        int count = 0;

        for (char c : text.toCharArray()) {

            if (c == character) {
                count++;
            }

        }

        return count;
    }

}
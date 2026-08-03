package com.example.service;

import org.springframework.stereotype.Service;

@Service
public class ScoreAggregatorService {

    public double calculateFinalScore(
            double ruleScore,
            double sourceScore,
            double aiScore) {

        /*
         * Weight Distribution
         * -------------------
         * Rule Engine       -> 20%
         * Trusted Sources   -> 30%
         * Gemini AI         -> 50%
         */

        double finalScore =
                (ruleScore * 0.20)
              + (sourceScore * 0.30)
              + (aiScore * 0.50);

        // Score should always remain between 0 and 100
        if (finalScore > 100) {
            finalScore = 100;
        }

        if (finalScore < 0) {
            finalScore = 0;
        }

        // Round to 2 decimal places
        return Math.round(finalScore * 100.0) / 100.0;
    }

    public String getVerdict(double score) {

        if (score >= 80) {
            return "Likely Genuine";
        }

        if (score >= 50) {
            return "Needs Verification";
        }

        return "Likely Fake";
    }

}
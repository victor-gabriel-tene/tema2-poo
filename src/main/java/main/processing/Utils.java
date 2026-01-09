package main.processing;

import java.util.List;

public class Utils {
    public static double round(double n) {
        return Math.round(n * 100.0) / 100.0;
    }

    public static double calculateFinalImpact(double baseScore, double maxValue) {
        return Math.min(100.0, (baseScore * 100.0) / maxValue);
    }

    public static double calculateAverageImpact(List<Double> scores) {
        return scores.stream()
                .mapToDouble(Double::doubleValue)
                .average().orElse(0.0);
    }

    public static String convertScoreToText(double score) {
        if (score >= 0 && score <= 24) {
            return "NEGLIGIBLE";
        }
        if (score >= 25 && score <= 49) {
            return "MODERATE";
        }
        if (score >= 50 && score <= 74) {
            return "SIGNIFICANT";
        }
        return "MAJOR";
    }
}

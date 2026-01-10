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
        return Utils.round(scores.stream()
                .mapToDouble(Double::doubleValue)
                .average().orElse(0.0));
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

    public static double averageResolvedTicketType(int bug, int feature, int ui) {
        return (bug + feature + ui) / 3.0;
    }

    public static double standardDeviation(int bug, int feature, int ui) {
        double mean = averageResolvedTicketType(bug, feature, ui);
        double variance = (Math.pow(bug - mean, 2) + Math.pow(feature - mean, 2) + Math.pow(ui - mean, 2)) / 3.0;
        return Math.sqrt(variance);
    }

    public static double ticketDiversityFactor(int bug, int feature, int ui) {
        double mean = averageResolvedTicketType(bug, feature, ui);

        // dacă nu există tichete, diversitatea este 0
        if (mean == 0.0) {
            return 0.0;
        }

        double std = standardDeviation(bug, feature, ui);
        return std / mean;
    }
}

package main.processing;

import java.util.List;

/**
 * Implements some utility methods used by the given commands.
 */
public final class Utils {
    private Utils() { }

    private static final double ONE_HUNDRED = 100.0;
    private static final double BUG_TYPE_COUNT = 3.0;

    /**
     * Rounds the given number.
     * @param n the number to be rounded.
     * @return the rounded number.
     */
    public static double round(final double n) {
        return Math.round(n * ONE_HUNDRED) / ONE_HUNDRED;
    }

    /**
     * Calculates the final impact score for the CustomerImpact, TicketRisk and
     * ResolutionEfficiency reports.
     * @param baseScore the initial impact score.
     * @param maxValue the maximum value allowed for each report type.
     * @return the final impact score.
     */
    public static double calculateFinalImpact(final double baseScore, final double maxValue) {
        return Math.min(ONE_HUNDRED, (baseScore * ONE_HUNDRED) / maxValue);
    }

    /**
     * Calculates the average impact score of multiple reports.
     * @param scores the list that contains the impact scores of each report.
     * @return the average impact score.
     */
    public static double calculateAverageImpact(final List<Double> scores) {
        return Utils.round(scores.stream()
                .mapToDouble(Double::doubleValue)
                .average().orElse(0.0));
    }

    /**
     * Converts the TicketRisk impact score to a grade.
     * @param score the TicketRisk impact score.
     * @return the appropriate grade for the given impact score.
     */
    public static String convertScoreToText(final double score) {
        if (score >= 0 && score < 25) {
            return "NEGLIGIBLE";
        }
        if (score >= 25 && score < 50) {
            return "MODERATE";
        }
        if (score >= 50 && score < 75) {
            return "SIGNIFICANT";
        }
        return "MAJOR";
    }

    /**
     * Computes an average of all resolved tickets by type.
     * @param bug the number of BUG tickets.
     * @param feature the number of FEATURE_REQUEST tickets.
     * @param ui the number of UI_FEEDBACK tickets.
     * @return the average of the resolved tickets.
     */
    public static double averageResolvedTicketType(final int bug, final int feature, final int ui) {
        return (bug + feature + ui) / BUG_TYPE_COUNT;
    }

    /**
     * Computes the standard deviation of the resolved tickets.
     * @param bug the number of BUG tickets.
     * @param feature the number of FEATURE_REQUEST tickets.
     * @param ui the number of UI_FEEDBACK tickets.
     * @return the calculated standard deviation value.
     */
    public static double standardDeviation(final int bug, final int feature, final int ui) {
        double mean = averageResolvedTicketType(bug, feature, ui);
        double variance = (Math.pow(bug - mean, 2)
                + Math.pow(feature - mean, 2)
                + Math.pow(ui - mean, 2)) / BUG_TYPE_COUNT;
        return Math.sqrt(variance);
    }

    /**
     * Computes the diversity factor of the resolved tickets.
     * @param bug the number of BUG tickets.
     * @param feature the number of FEATURE_REQUEST tickets.
     * @param ui the number of UI_FEEDBACK tickets.
     * @return the ticket diversity factor.
     */
    public static double ticketDiversityFactor(final int bug, final int feature, final int ui) {
        double mean = averageResolvedTicketType(bug, feature, ui);

        if (mean == 0.0) {
            return 0.0;
        }

        double std = standardDeviation(bug, feature, ui);
        return std / mean;
    }
}

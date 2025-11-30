package entities.Soil;

import lombok.Getter;

@Getter
public class SwampSoil extends Soil {
    private static final double BLOCK_MULTIPLIER = 10.0;
    private static final double NITROGEN_WEIGHT = 1.1;
    private static final double ORGANIC_WEIGHT = 2.2;
    private static final double WATERLOG_PENALTY = 5.0;
    private static final double MAX_PERCENTAGE = 100.0;

    private final double waterLogging;

    public SwampSoil(final String name, final double mass, final String type,
                     final double nitrogen, final double waterRetention,
                     final double soilpH, final double organicMatter,
                     final double waterLogging) {
        super(name, mass, type, nitrogen, waterRetention, soilpH, organicMatter);
        this.waterLogging = waterLogging;
    }

    /**
     * Calculates the blocking factor based primarily on water logging.
     *
     * @return The blocking score.
     */
    @Override
    public double soilBlock() {
        return waterLogging * BLOCK_MULTIPLIER;
    }

    /**
     * Calculates the quality of the swamp soil.
     * Penalized heavily by water logging.
     *
     * @return The quality score.
     */
    @Override
    public double soilQuality() {
        double score = (nitrogen * NITROGEN_WEIGHT)
                + (organicMatter * ORGANIC_WEIGHT) - (waterLogging * WATERLOG_PENALTY);
        double normalizeScore = Math.max(0, Math.min(MAX_PERCENTAGE, score));

        return Math.round(normalizeScore * MAX_PERCENTAGE) / MAX_PERCENTAGE;
    }
}

package entities.Soil;

import lombok.Getter;

@Getter
public class ForestSoil extends Soil {
    private static final double RETENTION_BLOCK_WEIGHT = 0.6;
    private static final double LITTER_BLOCK_WEIGHT = 0.4;
    private static final double BLOCK_NORMALIZER = 80.0;
    private static final double NITROGEN_WEIGHT = 1.2;
    private static final double ORGANIC_WEIGHT = 2.0;
    private static final double RETENTION_WEIGHT = 1.5;
    private static final double LITTER_WEIGHT = 0.3;
    private static final double MAX_PERCENTAGE = 100.0;

    private final double leafLitter;

    public ForestSoil(final String name, final double mass, final String type,
                      final double nitrogen, final double waterRetention,
                      final double soilpH, final double organicMatter, final double leafLitter) {
        super(name, mass, type, nitrogen, waterRetention, soilpH, organicMatter);
        this.leafLitter = leafLitter;
    }

    /**
     * Calculates the blocking factor based on water retention and leaf litter.
     *
     * @return The blocking score.
     */
    @Override
    public double soilBlock() {
        return (waterRetention * RETENTION_BLOCK_WEIGHT
                + leafLitter * LITTER_BLOCK_WEIGHT) / BLOCK_NORMALIZER * MAX_PERCENTAGE;
    }

    /**
     * Calculates the quality of the forest soil.
     * Benefited by organic matter and water retention.
     *
     * @return The quality score.
     */
    @Override
    public double soilQuality() {
        double score = (nitrogen * NITROGEN_WEIGHT) + (organicMatter * ORGANIC_WEIGHT)
                + (waterRetention * RETENTION_WEIGHT) + (leafLitter * LITTER_WEIGHT);
        double normalizeScore = Math.max(0, Math.min(MAX_PERCENTAGE, score));

        return Math.round(normalizeScore * MAX_PERCENTAGE) / MAX_PERCENTAGE;
    }
}

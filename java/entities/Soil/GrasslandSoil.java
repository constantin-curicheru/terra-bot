package entities.Soil;

import lombok.Getter;

@Getter
public class GrasslandSoil extends Soil {
    private static final double BASE_BLOCK = 50.0;
    private static final double RETENTION_BLOCK_WEIGHT = 0.5;
    private static final double BLOCK_NORMALIZER = 75.0;
    private static final double NITROGEN_WEIGHT = 1.3;
    private static final double ORGANIC_WEIGHT = 1.5;
    private static final double ROOT_WEIGHT = 0.8;
    private static final double MAX_PERCENTAGE = 100.0;

    private final double rootDensity;

    public GrasslandSoil(final String name, final double mass, final String type,
                      final double nitrogen, final double waterRetention,
                      final double soilpH, final double organicMatter, final double rootDensity) {
        super(name, mass, type, nitrogen, waterRetention, soilpH, organicMatter);
        this.rootDensity = rootDensity;
    }

    /**
     * Calculates the blocking factor based on root density and water retention.
     *
     * @return The blocking score.
     */
    @Override
    public double soilBlock() {
        return ((BASE_BLOCK - rootDensity) + waterRetention * RETENTION_BLOCK_WEIGHT)
                / BLOCK_NORMALIZER * MAX_PERCENTAGE;
    }

    /**
     * Calculates the quality of the grassland soil.
     *
     * @return The quality score.
     */
    @Override
    public double soilQuality() {
        double score = (nitrogen * NITROGEN_WEIGHT)
                + (organicMatter * ORGANIC_WEIGHT) + (rootDensity * ROOT_WEIGHT);
        double normalizeScore = Math.max(0, Math.min(MAX_PERCENTAGE, score));
        return Math.round(normalizeScore * MAX_PERCENTAGE) / MAX_PERCENTAGE;
    }
}

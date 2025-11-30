package entities.Soil;

import lombok.Getter;

@Getter
public class TundraSoil extends Soil {
    private static final double BASE_BLOCK = 50.0;
    private static final double BLOCK_NORMALIZER = 50.0;
    private static final double NITROGEN_WEIGHT = 0.7;
    private static final double ORGANIC_WEIGHT = 0.5;
    private static final double PERMAFROST_PENALTY = 1.5;
    private static final double MAX_PERCENTAGE = 100.0;

    private final double permafrostDepth;

    public TundraSoil(final String name, final double mass, final String type,
                      final double nitrogen, final double waterRetention,
                      final double soilpH, final double organicMatter,
                      final double permafrostDepth) {
        super(name, mass, type, nitrogen, waterRetention, soilpH, organicMatter);
        this.permafrostDepth = permafrostDepth;
    }

    /**
     * Calculates the blocking factor based on permafrost depth.
     *
     * @return The blocking score.
     */
    @Override
    public double soilBlock() {
        return (BASE_BLOCK - permafrostDepth) / BLOCK_NORMALIZER * MAX_PERCENTAGE;
    }

    /**
     * Calculates the quality of the tundra soil.
     * Penalized by permafrost depth.
     *
     * @return The quality score.
     */
    @Override
    public double soilQuality() {
        double score = (nitrogen * NITROGEN_WEIGHT)
                + (organicMatter * ORGANIC_WEIGHT) - (permafrostDepth * PERMAFROST_PENALTY);
        double normalizeScore = Math.max(0, Math.min(MAX_PERCENTAGE, score));

        return Math.round(normalizeScore * MAX_PERCENTAGE) / MAX_PERCENTAGE;
    }
}

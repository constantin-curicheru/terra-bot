package entities.Soil;

import lombok.Getter;

@Getter
public class DesertSoil extends Soil {
    private static final double NITROGEN_WEIGHT = 0.5;
    private static final double RETENTION_WEIGHT = 0.3;
    private static final double SALINITY_PENALTY = 2.0;
    private static final double MAX_PERCENTAGE = 100.0;

    private final double salinity;

    public DesertSoil(final String name, final double mass, final String type,
                      final double nitrogen, final double waterRetention,
                      final double soilpH, final double organicMatter, final double salinity) {
        super(name, mass, type, nitrogen, waterRetention, soilpH, organicMatter);
        this.salinity = salinity;
    }

    /**
     * Calculates the blocking factor based on water retention and salinity.
     *
     * @return The blocking score.
     */
    @Override
    public double soilBlock() {
        return (MAX_PERCENTAGE - waterRetention + salinity) / MAX_PERCENTAGE * MAX_PERCENTAGE;
    }

    /**
     * Calculates the quality of the desert soil.
     * Heavily penalized by salinity.
     *
     * @return The quality score.
     */
    @Override
    public double soilQuality() {
        double score = (nitrogen * NITROGEN_WEIGHT)
                + (waterRetention * RETENTION_WEIGHT) - (salinity * SALINITY_PENALTY);
        double normalizeScore = Math.max(0, Math.min(MAX_PERCENTAGE, score));

        return Math.round(normalizeScore * MAX_PERCENTAGE) / MAX_PERCENTAGE;
    }
}

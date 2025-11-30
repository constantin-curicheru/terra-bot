package entities;

import lombok.Getter;

import static java.lang.Math.abs;

@Getter
public class Water extends Entity {
    private static final double PURITY_WEIGHT = 0.3;
    private static final double PH_WEIGHT = 0.2;
    private static final double SALINITY_WEIGHT = 0.15;
    private static final double TURBIDITY_WEIGHT = 0.1;
    private static final double CONTAMINANT_WEIGHT = 0.15;
    private static final double FROZEN_WEIGHT = 0.2;
    private static final double NORMALIZATION_FACTOR = 100.0;
    private static final double MAX_SALINITY = 350.0;
    private static final double IDEAL_PH = 7.5;
    private static final int GOOD_THRESHOLD = 70;
    private static final int MODERATE_THRESHOLD = 40;

    private final double salinity;
    private final double pH;
    private final double purity;
    private final double turbidity;
    private final double contaminantIndex;
    private final boolean isFrozen;

    public Water(final String name, final double mass, final String type, final double salinity,
                 final double pH, final double purity, final double turbidity,
                 final double contaminantIndex, final boolean isFrozen) {
        super(name, mass, type);
        this.salinity = salinity;
        this.pH = pH;
        this.purity = purity;
        this.turbidity = turbidity;
        this.contaminantIndex = contaminantIndex;
        this.isFrozen = isFrozen;
    }

    /**
     * Calculates the numerical quality score of the water.
     * Based on weighted factors of purity, pH, salinity, etc.
     *
     * @return The calculated quality score (0-100).
     */
    public double waterQuality() {
        double purityScore = purity / NORMALIZATION_FACTOR;
        double pHScore = 1 - abs(pH - IDEAL_PH) / IDEAL_PH;
        double salinityScore = 1 - (salinity / MAX_SALINITY);
        double turbidityScore = 1 - (turbidity / NORMALIZATION_FACTOR);
        double contaminantScore = 1 - (contaminantIndex / NORMALIZATION_FACTOR);
        double frozenScore = isFrozen ? 1 : 0;

        return (PURITY_WEIGHT * purityScore
                + PH_WEIGHT * pHScore
                + SALINITY_WEIGHT * salinityScore
                + TURBIDITY_WEIGHT * turbidityScore
                + CONTAMINANT_WEIGHT * contaminantScore
                + FROZEN_WEIGHT * frozenScore) * NORMALIZATION_FACTOR;
    }

    /**
     * Determines the qualitative description of the water quality.
     *
     * @return "good", "moderate", or "poor".
     */
    public String getWaterQuality() {
        double quality = waterQuality();
        if (quality >= GOOD_THRESHOLD) {
            return "good";
        } else if (quality >= MODERATE_THRESHOLD) {
            return "moderate";
        } else {
            return "poor";
        }
    }
}

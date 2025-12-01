package entities.Soil;

import entities.Entity;
import lombok.Getter;

@Getter
public abstract class Soil extends Entity {
    private static final double MAX_PERCENTAGE = 100.0;
    private static final double GOOD_THRESHOLD = 70.0;
    private static final double MODERATE_THRESHOLD = 40.0;

    protected double nitrogen;
    protected double waterRetention;
    protected double soilpH;
    protected double organicMatter;

    public Soil(final String name, final double mass, final String type, final double nitrogen,
                final double waterRetention, final double soilpH, final double organicMatter) {
        super(name, mass, type);
        this.nitrogen = nitrogen;
        this.waterRetention = waterRetention;
        this.soilpH = soilpH;
        this.organicMatter = organicMatter;
    }

    /**
     * Gets the normalized organic matter score.
     *
     * @return A value between 0 and 100, rounded to two decimal places.
     */
    public double getOrganicMatter() {
        double normalizeScore = Math.max(0, Math.min(MAX_PERCENTAGE, organicMatter));
        return Math.round(normalizeScore * MAX_PERCENTAGE) / MAX_PERCENTAGE;
    }

    /**
     * Gets the normalized water retention score.
     *
     * @return A value between 0 and 100, rounded to two decimal places.
     */
    public double getWaterRetention() {
        double normalizeScore = Math.max(0, Math.min(MAX_PERCENTAGE, waterRetention));
        return Math.round(normalizeScore * MAX_PERCENTAGE) / MAX_PERCENTAGE;
    }

    /**
     * Increases the water retention capacity.
     *
     * @param waterRetentionAmount The amount to add to the current water retention.
     */
    public void incWaterRetention(final double waterRetentionAmount) {
        this.waterRetention += waterRetentionAmount;
    }

    /**
     * Increases the organic matter content.
     *
     * @param organicMatterAmount The amount to add to the current organic matter.
     */
    public void incOrganicMatter(final double organicMatterAmount) {
        this.organicMatter += organicMatterAmount;
    }

    /**
     * Calculates the possibility to block the robot.
     *
     * @return A score representing the blocking factor.
     */
    public abstract double soilBlock();

    /**
     * Calculates the overall quality score of the soil.
     *
     * @return A numeric quality score.
     */
    public abstract double soilQuality();

    /**
     * Determines the qualitative description of the soil quality.
     *
     * @return "good", "moderate", or "poor".
     */
    public String getSoilQuality() {
        double score = soilQuality();
        if (score >= GOOD_THRESHOLD) {
            return "good";
        } else if (score >= MODERATE_THRESHOLD) {
            return "moderate";
        } else {
            return "poor";
        }
    }
}

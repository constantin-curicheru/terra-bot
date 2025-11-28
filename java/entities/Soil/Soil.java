package entities.Soil;

import entities.Entity;
import lombok.Getter;

@Getter
public abstract class Soil extends Entity {
    protected double nitrogen;
    protected double waterRetention;
    protected double soilpH;
    protected double organicMatter;

    public Soil(String name, double mass, String type, double nitrogen, double waterRetention, double soilpH, double organicMatter) {
        super(name, mass, type);
        this.nitrogen = nitrogen;
        this.waterRetention = waterRetention;
        this.soilpH = soilpH;
        this.organicMatter = organicMatter;
    }

    public double getWaterRetention() {
        double normalizeScore = Math.max(0, Math.min(100, waterRetention));
        return Math.round(normalizeScore * 100.0) / 100.0;
    }

    public void incWaterRetention(double waterRetention) {
        this.waterRetention += waterRetention;
    }

    public void incOrganicMatter(double organicMatter) {
        this.organicMatter += organicMatter;
    }

    public abstract double soilBlock();
    public abstract double soilQuality();

    public String getSoilQuality() {
        double score = soilQuality();
        if (score >= 70) {
            return "good";
        } else if (score >= 40) {
            return "moderate";
        } else {
            return "poor";
        }
    }
}

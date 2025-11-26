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

    public abstract double soil_block();
    public abstract double soil_quality();

    public String getSoilQuality() {
        double score = soil_quality();
        if (score >= 70) {
            return "good";
        } else if (score >= 40) {
            return "moderate";
        } else {
            return "poor";
        }
    }
}

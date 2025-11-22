package entities.Air;

import entities.Entity;

public abstract class Air extends Entity {
    protected double humidity;
    protected double temperature;
    protected double oxygenLevel;

    public Air(String name, double mass) {
        super(name, mass);
    }

    public abstract double getMaxScore();
    public abstract double airQualityScore();

    public double airToxicity() {
        double qualityScore = airQualityScore();
        double maxScore = getMaxScore();
        double toxicityAQ = 100 * (1 - qualityScore / maxScore);

        return Math.round(toxicityAQ * 100.0) / 100.0;
    }

    public boolean isAirToxic() {
        double qualityScore = airQualityScore();
        double maxScore = getMaxScore();
        double toxicityAQ = 100 * (1 - qualityScore / maxScore);

        return toxicityAQ > (0.8 * maxScore);
    }
 }

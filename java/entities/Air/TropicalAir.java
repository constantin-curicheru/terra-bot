package entities.Air;

import fileio.CommandInput;
import lombok.Getter;

@Getter
public class TropicalAir extends Air {
    private static final double MAX_SCORE = 82;
    private double co2Level;
    private double rainfall = 0;

    public TropicalAir(String name, double mass, String type, double humidity, double temperature, double oxygenLevel, double co2Level) {
        super(name, mass, type,humidity, temperature, oxygenLevel);
        this.co2Level = co2Level;
    }

    public double getCo2Level() {
        return Math.round(co2Level * 100.0) / 100.0;
    }

    @Override
    public double getMaxScore() {
        return MAX_SCORE;
    }

    @Override
    public double airQualityScore() {
        double score = (oxygenLevel * 2) + (humidity * 0.5) - (co2Level * 0.01);
        double normalizeScore = Math.max(0, Math.min(100, score));
        double finalScore = Math.round(normalizeScore * 100) / 100.0;

        if (rainfall > 0) {
            finalScore += rainfall * 0.3;
        }

        return finalScore;
    }

    @Override
    public boolean changeWeatherImpact(CommandInput commandInput) {
        if (commandInput.getRainfall() != 0) {
            rainfall = commandInput.getRainfall();
            return true;
        }
        return false;
    }

    @Override
    public void resetWeather() {
        rainfall = 0;
    }
}

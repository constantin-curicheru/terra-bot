package entities.Soil;

import entities.Entity;

public abstract class Soil extends Entity {
    protected double nitrogen;
    protected double waterRetention;
    protected double soilpH;
    protected double organicMatter;

    public Soil(String name) {
        super(name);
    }

    public abstract double soil_block();
    public abstract double soil_quality();
}

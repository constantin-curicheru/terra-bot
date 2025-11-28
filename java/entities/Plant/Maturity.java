package entities.Plant;

public enum Maturity {
    YOUNG(0.2),
    MATURE(0.7),
    OLD(0.4),
    DEAD(0.0);

    public final double oxygenFromMaturity;

    private Maturity(double maturity) {
        this.oxygenFromMaturity = maturity;
    }
}

package entities.Plant;

public enum Maturity {
    YOUNG(0.2),
    MATURE(0.7),
    OLD(0.4),
    DEAD(0.0);

    public final double oxigen_from_maturity;

    private Maturity(double maturity) {
        this.oxigen_from_maturity = maturity;
    }
}

package entities.Plant;

import lombok.Getter;

@Getter
public enum Maturity {
    YOUNG(0.2),
    MATURE(0.7),
    OLD(0.4),
    DEAD(0.0);

    private final double oxygenFromMaturity;

    Maturity(final double maturity) {
        this.oxygenFromMaturity = maturity;
    }
}

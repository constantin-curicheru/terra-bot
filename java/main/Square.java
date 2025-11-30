package main;

import entities.Air.Air;
import entities.Animals.Animal;
import entities.Animals.State;
import entities.Entity;
import entities.Plant.Plant;
import entities.Soil.Soil;
import entities.Water;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Square {
    private static final double ENV_UPDATE_AMOUNT = 0.1;

    private Air air;
    private Soil soil;
    private Water water;
    private Plant plant;
    private Animal animal;

    /**
     * Resolves interactions between entities present in this square based on the
     * current timestamp. Updates states for plants growing, animals getting sick,
     * and environmental factors change.
     *
     * @param currentTimestamp The current simulation time.
     */
    public void solveInteractions(final int currentTimestamp) {
        // Air → Animal
        if (air.isAirToxic()) {
            if (animal != null && animal.isScanned()) {
                int timestampDiff = currentTimestamp - animal.getScannedTimestamp();
                if (timestampDiff > 0) {
                    animal.setState(State.SICK);
                }
            }
        }
        // Soil → Plant
        if (plant != null && plant.isScanned()) {
            int timestampDiff = currentTimestamp - plant.getScannedTimestamp();
            if (timestampDiff > 0) {
                plant.grow();
                if (plant.isDead()) {
                    plant = null;
                }
            }
        }
        // Water → Plant & Air & Soil
        if (water != null && water.isScanned()) {
            int timestampDiffWater = currentTimestamp - water.getScannedTimestamp();
            if (plant != null && plant.isScanned() && timestampDiffWater > 0) {
                int timestampDiffPlant = currentTimestamp - plant.getScannedTimestamp();
                // Make sure updates don't happen exactly when it was scanned
                if (timestampDiffPlant > 0) {
                    plant.grow();
                    if (plant.isDead()) {
                        plant = null;
                    }
                }
            }
            // Every 2 iterations
            if (timestampDiffWater > 0 && timestampDiffWater % 2 == 0) {
                if (soil != null) {
                    soil.incWaterRetention(ENV_UPDATE_AMOUNT);
                }
                if (air != null) {
                    air.incHumidity(ENV_UPDATE_AMOUNT);
                }
            }
        }
        // Plant → Air
        if (plant != null && plant.isScanned()) {
            if (air != null) {
                int timestampDiff = currentTimestamp - plant.getScannedTimestamp();
                // Make sure updates don't happen exactly when it was scanned
                if (timestampDiff > 0) {
                    air.incOxygenLevel(plant.calculateTotalOxygen());
                }
            }
        }
        // Animal → Soil & Water & Plant in moveAnimal

    }

    /**
     * Calculates the difficulty score of this square for the Robot.
     * Used for pathfinding logic.
     *
     * @return An integer representing the traversal cost/risk.
     */
    public int getScore() {
        double sum = 0;
        int count = 0;

        double possibilityToGetStuckInSoil = this.getSoil().soilBlock();
        double possibilityToGetDamagedByAir = this.getAir().airToxicity();
        count += 2;

        double possibilityToBeAttackedByAnimal = 0;
        if (this.hasAnimal()) {
            possibilityToBeAttackedByAnimal = this.animal.animalAttack();
            count++;
        }

        double possibilityToGetStuckInPlants = 0;
        if (this.hasPlant()) {
            possibilityToGetStuckInPlants = this.plant.plantBlocking();
            count++;
        }
        sum = possibilityToGetStuckInSoil + possibilityToGetDamagedByAir
                + possibilityToBeAttackedByAnimal + possibilityToGetStuckInPlants;

        double mean = Math.abs(sum / count);
        return (int) Math.round(mean);
    }

    /**
     * Adds an entity to this square, updating the specific entity reference
     * based on its type.
     *
     * @param entity The entity to add.
     */
    public void addEntity(final Entity entity) {
        switch (entity) {
            case null -> {
                return;
            }
            case Air airEnt -> this.air = airEnt;
            case Soil soilEnt -> this.soil = soilEnt;
            case Water waterEnt -> this.water = waterEnt;
            case Plant plantEnt -> this.plant = plantEnt;
            case Animal animalEnt -> this.animal = animalEnt;
            default -> {
            }
        }
    }

    /**
     * Checks if water is present in this square.
     *
     * @return true if water exists, false otherwise.
     */
    public boolean hasWater() {
        return water != null;
    }

    /**
     * Checks if an animal is present in this square.
     *
     * @return true if an animal exists, false otherwise.
     */
    public boolean hasAnimal() {
        return animal != null;
    }

    /**
     * Checks if a plant is present in this square.
     *
     * @return true if a plant exists, false otherwise.
     */
    public boolean hasPlant() {
        return plant != null;
    }
}

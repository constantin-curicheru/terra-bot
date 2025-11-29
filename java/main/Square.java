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
    private Air air;
    private Soil soil;
    private Water water;
    private Plant plant;
    private Animal animal;

    public void solveInteractions(int currentTimestamp) {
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
                    soil.incWaterRetention(0.1);
                }
                if (air != null) {
                    air.incHumidity(0.1);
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

    public int getScore() {
        double sum = 0;
        int count = 0;

        double possibilityToGetStuckInSoil = this.getSoil().soilBlock();
        double possibilityToGetDamagedByAir = this.getAir().airToxicity();
        count += 2;

        double possibilityToBeAttackedByAnimal = 0;
        if (this.hasAnimal()) {
            possibilityToBeAttackedByAnimal = this.animal.animal_attack();
            count++;
        }

        double possibilityToGetStuckInPlants = 0;
        if (this.hasPlant()) {
            possibilityToGetStuckInPlants = this.plant.plantBlocking();
            count++;
        }
        sum = possibilityToGetStuckInSoil + possibilityToGetDamagedByAir + possibilityToBeAttackedByAnimal + possibilityToGetStuckInPlants;

        double mean = Math.abs(sum / count);
        return (int) Math.round(mean);
    }

    public void addEntity(Entity entity) {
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

    public boolean hasWater() {
        return water != null;
    }

    public boolean hasAnimal() {
        return animal != null;
    }

    public boolean hasPlant() {
        return plant != null;
    }
}

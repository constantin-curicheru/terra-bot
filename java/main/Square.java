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
                animal.setState(State.SICK);
            }
        }
        // Soil → Plant
        if (plant != null && plant.isScanned()) {
                plant.grow();
                if (plant.isDead()) {
                    plant = null;
                }
        }
        // Water → Plant & Air & Soil
        if (water != null && water.isScanned()) {
            int timestampDiff = currentTimestamp - water.getScannedTimestamp();
            if (plant != null && plant.isScanned() && timestampDiff > 0) {
                plant.grow();
                if (plant.isDead()) {
                    plant = null;
                }
            }
            // Every 2 iterations
            if (timestampDiff > 0 && timestampDiff % 2 == 0) {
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
                if (timestampDiff > 0) {
                    air.incOxygenLevel(plant.calculateTotalOxygen());
                }
            }
        }
        // Animal → Soil & Water & Plant
        if (animal != null && animal.isScanned()) {
            if (soil != null && (animal.getState() == State.WELL_FED)) {
                if (currentTimestamp - animal.getAteTimestamp() > 0) {
                    soil.incOrganicMatter(animal.getFecalOrganicMass());
                }
            }
            if (water != null) {
                // TODO
            }
            if (plant != null) {
                // TODO
            }
        }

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

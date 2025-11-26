package main;

import entities.Air.Air;
import entities.Animals.Animal;
import entities.Entity;
import entities.Plant.Plant;
import entities.Soil.Soil;
import entities.Water;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Square {
    private Air air;
    private Soil soil;
    private Water water;
    private List<Plant> plants;
    private List<Animal> animals;

    public Square() {
        this.plants = new ArrayList<>();
        this.animals = new ArrayList<>();
    }

    public int getScore() {
        double sum = 0;
        int count = 0;

        double possibilityToGetStuckInSoil = this.getSoil().soil_block();
        double possibilityToGetDamagedByAir = this.getAir().airToxicity();
        count += 2;

        double possibilityToBeAttackedByAnimal = 0;
        if (!this.getAnimals().isEmpty()) {
            possibilityToBeAttackedByAnimal = this.getAnimals().getFirst().animal_attack();
            count++;
        }

        double possibilityToGetStuckInPlants = 0;
        if (!this.getPlants().isEmpty()) {
            possibilityToGetStuckInPlants = this.getPlants().getFirst().plant_blocking();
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
            case Plant plant -> this.plants.add(plant);
            case Animal animal -> this.animals.add(animal);
            default -> {
            }
        }
    }

    public boolean hasWater() {
        return water != null;
    }

    public boolean hasAnimals() {
        return !animals.isEmpty();
    }

    public boolean hasPlants() {
        return !plants.isEmpty();
    }
}

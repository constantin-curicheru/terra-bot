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

    public void addEntity(Entity entity) {
        switch (entity) {
            case null -> {
                return;
            }
            case Air air1 -> this.air = air1;
            case Soil soil1 -> this.soil = soil1;
            case Water water1 -> this.water = water1;
            case Plant plant -> this.plants.add(plant);
            case Animal animal -> this.animals.add(animal);
            default -> {
            }
        }
    }
}

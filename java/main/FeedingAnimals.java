package main;

import entities.Animals.Animal;
import entities.Animals.Carnivores;
import entities.Animals.Parasites;
import entities.Animals.State;
import entities.Plant.Plant;
import entities.Water;

public class FeedingAnimals {
    private final Square currentSquare;
    private final Square nextSquare;
    private final Animal animal;
    private final int currentTimestamp;

    public FeedingAnimals(int currentTimestamp, Square currentSquare, Square nextSquare) {
        this.currentSquare = currentSquare;
        this.nextSquare = nextSquare;
        this.animal = currentSquare.getAnimal();
        this.currentTimestamp = currentTimestamp;
    }

    public void feedAnimal() {
        if (animal instanceof Carnivores || animal instanceof Parasites) {
            // If the animal is Carnivore or Parasite
            if (nextSquare.getAnimal() != null) {
                eatAnimalOnNextSquare();
            } else {
                eatWaterOrPlant();
            }
        } else {
            // If the animal is not Carnivore or Parasite
            eatWaterOrPlant();
        }
    }

    private void eatAnimalOnNextSquare() {
        // animal eats pray
        animal.incMass(nextSquare.getAnimal().getMass());

        // set organic matter
        updateAnimalFecal(0.5);
    }

    private void eatWaterOrPlant() {
        // If both Water and Plant exist and are scanned
        Plant plant = nextSquare.getPlant();
        Water water = nextSquare.getWater();
        if ((water != null) && water.isScanned() &&
                (plant != null) && plant.isScanned()) {
            double intakeRate = 0.08;
            double waterMass = water.getMass();
            double waterToDrink = Math.min(animal.getMass() * intakeRate, waterMass);

            // Removing water from the source
            water.decMass(waterToDrink);

            animal.incMass(waterToDrink + plant.getMass());

            // Setting organicMatter for soil TODO make it work after a iteration
            updateAnimalFecal(0.8);

            // Kill plant
            nextSquare.setPlant(null);
            return;
        }

        if ((water != null) && water.isScanned()) {
            double intakeRate = 0.08;
            double waterMass = water.getMass();
            double waterToDrink = Math.min(animal.getMass() * intakeRate, waterMass);

            // Removing water from the source
            water.decMass(waterToDrink);

            animal.incMass(waterToDrink);

            updateAnimalFecal(0.5);
            return;
        }
        if ((plant != null) && plant.isScanned()) {
            animal.incMass(plant.getMass());
            updateAnimalFecal(0.5);
            // Kill plant
            nextSquare.setPlant(null);
            return;
        }
    }

    private void updateAnimalFecal(double fecalMass) {
        animal.setFecalOrganicMass(fecalMass);
        animal.setState(State.WELL_FED);
        animal.setAteTimestamp(currentTimestamp);
    }
}

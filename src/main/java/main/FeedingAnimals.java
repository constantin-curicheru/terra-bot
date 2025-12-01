package main;

import entities.Animals.Animal;
import entities.Animals.Carnivores;
import entities.Animals.Parasites;
import entities.Animals.State;
import entities.Plant.Plant;
import entities.Water;

public class FeedingAnimals {
    private static final double STANDARD_FECAL_AMOUNT = 0.8;
    private static final double MIXED_FECAL_AMOUNT = 0.8;
    private static final double WATER_INTAKE_RATE = 0.08;

    private final Square nextSquare;
    private final Square currentSquare;
    private final Animal animal;
    private final int currentTimestamp;

    public FeedingAnimals(final int currentTimestamp, final Square currentSquare,
                          final Square nextSquare) {
        this.nextSquare = nextSquare;
        this.currentSquare = currentSquare;
        this.animal = currentSquare.getAnimal();
        this.currentTimestamp = currentTimestamp;
    }

    /**
     * Executes the feeding process. Determines if the animal is a carnivore/parasite
     * or herbivore and delegates to the appropriate feeding method.
     */
    public void feedAnimal() {
        // If there is something to eat on the current square
        eatWaterOrPlant(currentSquare);

        if (animal instanceof Carnivores || animal instanceof Parasites) {
            // If the animal is Carnivore or Parasite
            if (nextSquare.getAnimal() != null) {
                eatAnimalOnNextSquare();
            } else {
                eatWaterOrPlant(nextSquare);
            }
        } else {
            // If the animal is not Carnivore or Parasite
            eatWaterOrPlant(nextSquare);
        }
    }

    private void eatAnimalOnNextSquare() {
        // animal eats pray
        animal.incMass(nextSquare.getAnimal().getMass());

        // set organic matter
        increaseAnimalFecal(STANDARD_FECAL_AMOUNT);
    }

    private void eatWaterOrPlant(final Square square) {
        // If both Water and Plant exist and are scanned
        Plant plant = square.getPlant();
        Water water = square.getWater();
        if ((water != null) && water.isScanned()
                && (plant != null) && plant.isScanned()) {
            double waterMass = water.getMass();
            double waterToDrink = Math.min(animal.getMass() * WATER_INTAKE_RATE, waterMass);
            // Removing water from the source and deleting it if it's empty
            water.decMass(waterToDrink);
            if (water.getMass() <= 0) {
                square.setWater(null);
            }

            animal.incMass(waterToDrink + plant.getMass());

            // Setting organicMatter for soil TODO make it work after a iteration
            increaseAnimalFecal(MIXED_FECAL_AMOUNT);

            // Kill plant
            square.setPlant(null);
            return;
        }

        // Drinking only water
        if ((water != null) && water.isScanned()) {
            double waterMass = water.getMass();
            double waterToDrink = Math.min(animal.getMass() * WATER_INTAKE_RATE, waterMass);
            // Removing water from the source and deleting it if it's empty
            water.decMass(waterToDrink);
            if (water.getMass() <= 0) {
                square.setWater(null);
            }

            animal.incMass(waterToDrink);

            increaseAnimalFecal(STANDARD_FECAL_AMOUNT);
            return;
        }

        // Eating only plant
        if ((plant != null) && plant.isScanned()) {
            animal.incMass(plant.getMass());
            increaseAnimalFecal(STANDARD_FECAL_AMOUNT);
            // Kill plant
            square.setPlant(null);
        }
    }

    private void increaseAnimalFecal(final double fecalMassAmount) {
        double currentFecalAmount = animal.getFecalOrganicMass();
        animal.setFecalOrganicMass(currentFecalAmount + fecalMassAmount);
        animal.setState(State.WELL_FED);
        animal.setAteTimestamp(currentTimestamp);
    }
}

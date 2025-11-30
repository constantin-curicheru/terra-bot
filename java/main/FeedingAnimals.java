package main;

import entities.Animals.Animal;
import entities.Animals.Carnivores;
import entities.Animals.Parasites;
import entities.Animals.State;
import entities.Plant.Plant;
import entities.Water;

public class FeedingAnimals {
    private static final double STANDARD_FECAL_AMOUNT = 0.5;
    private static final double MIXED_FECAL_AMOUNT = 0.8;
    private static final double WATER_INTAKE_RATE = 0.08;

    private final Square nextSquare;
    private final Animal animal;
    private final int currentTimestamp;

    public FeedingAnimals(final int currentTimestamp, final Square currentSquare,
                          final Square nextSquare) {
        this.nextSquare = nextSquare;
        this.animal = currentSquare.getAnimal();
        this.currentTimestamp = currentTimestamp;
    }

    /**
     * Executes the feeding process. Determines if the animal is a carnivore/parasite
     * or herbivore and delegates to the appropriate feeding method.
     */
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
        updateAnimalFecal(STANDARD_FECAL_AMOUNT);
    }

    private void eatWaterOrPlant() {
        // If both Water and Plant exist and are scanned
        Plant plant = nextSquare.getPlant();
        Water water = nextSquare.getWater();
        if ((water != null) && water.isScanned()
                && (plant != null) && plant.isScanned()) {
            double waterMass = water.getMass();
            double waterToDrink = Math.min(animal.getMass() * WATER_INTAKE_RATE, waterMass);

            // Removing water from the source
            water.decMass(waterToDrink);

            animal.incMass(waterToDrink + plant.getMass());

            // Setting organicMatter for soil TODO make it work after a iteration
            updateAnimalFecal(MIXED_FECAL_AMOUNT);

            // Kill plant
            nextSquare.setPlant(null);
            return;
        }

        if ((water != null) && water.isScanned()) {
            double waterMass = water.getMass();
            double waterToDrink = Math.min(animal.getMass() * WATER_INTAKE_RATE, waterMass);

            // Removing water from the source
            water.decMass(waterToDrink);

            animal.incMass(waterToDrink);

            updateAnimalFecal(STANDARD_FECAL_AMOUNT);
            return;
        }
        if ((plant != null) && plant.isScanned()) {
            animal.incMass(plant.getMass());
            updateAnimalFecal(STANDARD_FECAL_AMOUNT);
            // Kill plant
            nextSquare.setPlant(null);
        }
    }

    private void updateAnimalFecal(final double fecalMass) {
        animal.setFecalOrganicMass(fecalMass);
        animal.setState(State.WELL_FED);
        animal.setAteTimestamp(currentTimestamp);
    }
}

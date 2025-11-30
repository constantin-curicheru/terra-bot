package main;

import entities.Air.TemperateAir;
import entities.Air.DesertAir;
import entities.Air.MountainAir;
import entities.Air.PolarAir;
import entities.Air.TropicalAir;
import entities.Air.Air;
import entities.Animals.Carnivores;
import entities.Animals.Detritivores;
import entities.Animals.Herbivores;
import entities.Animals.Omnivores;
import entities.Animals.Parasites;
import entities.Animals.Animal;
import entities.Plant.Algae;
import entities.Plant.Ferns;
import entities.Plant.FloweringPlants;
import entities.Plant.GymnospermsPlants;
import entities.Plant.Mosses;
import entities.Plant.Plant;
import entities.Soil.DesertSoil;
import entities.Soil.ForestSoil;
import entities.Soil.GrasslandSoil;
import entities.Soil.Soil;
import entities.Soil.SwampSoil;
import entities.Soil.TundraSoil;
import entities.Water;
import fileio.AirInput;
import fileio.AnimalInput;
import fileio.CommandInput;
import fileio.PairInput;
import fileio.PlantInput;
import fileio.SimulationInput;
import fileio.SoilInput;
import fileio.WaterInput;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Simulation {
    private boolean isStarted;
    private SimMap simMap;
    private Robot robot;
    private int resumingTimestamp = 0;
    private int weatherChangeTimestamp = 0;
    private boolean isWeatherChanged = false;
    private int currentTimestamp = 1;
    private SimulationInput simulationInput;

    public Simulation(final SimulationInput simulationInput) {
        this.simulationInput = simulationInput;
    }

    /**
     * Changes the weather in the simulation based on the command input.
     * Sets the timestamp for when the weather effect concludes.
     *
     * @param commandInput The command containing weather change details.
     */
    public void changeWeather(final CommandInput commandInput) {
        weatherChangeTimestamp = currentTimestamp + 2;
        boolean weatherChanged = simMap.changeWeather(commandInput);
        if (weatherChanged) {
            isWeatherChanged = true;
        }
    }

    /**
     * Updates the simulation state for the current timestamp.
     * Handles weather resets, animal updates, and interaction resolutions.
     *
     */
    public void updateSimulation() {
        if (isWeatherChanged && currentTimestamp >= weatherChangeTimestamp) {
            simMap.resetWeather();
        }
        System.out.println("Current timestamp" + currentTimestamp);
        simMap.updateAnimals(currentTimestamp);
        simMap.updateInteractions(currentTimestamp);
    }

    /**
     * Initializes the simulation.
     * Sets up the map, robot, and populates the map with entities (Air, Soil, Water,
     * Plants, Animals) based on the input configuration.
     */
    public void startSimulation() {
        isStarted = true;
        String[] dimensions = simulationInput.getTerritoryDim().split("x");
        simMap = new SimMap(Integer.parseInt(dimensions[0]), Integer.parseInt(dimensions[1]));
        robot = new Robot();
        robot.setEnergyPoints(simulationInput.getEnergyPoints());

        // Adding entities depending on their type
        List<AirInput> airInputs = simulationInput.getTerritorySectionParams().getAir();
        for (AirInput airInput : airInputs) {
            List<PairInput> sections = airInput.getSections();
            for (PairInput section : sections) {
                int x = section.getX();
                int y = section.getY();
                simMap.addEntity(getSpecificAir(airInput), x, y);
            }
        }

        List<SoilInput> soilInputs = simulationInput.getTerritorySectionParams().getSoil();
        for (SoilInput soilInput : soilInputs) {
            List<PairInput> sections = soilInput.getSections();
            for (PairInput section : sections) {
                int x = section.getX();
                int y = section.getY();
                simMap.addEntity(getSpecificSoil(soilInput), x, y);
            }
        }

        List<WaterInput> waterInputs = simulationInput.getTerritorySectionParams().getWater();
        for (WaterInput waterInput : waterInputs) {
            List<PairInput> sections = waterInput.getSections();
            for (PairInput section : sections) {
                int x = section.getX();
                int y = section.getY();
                simMap.addEntity(getWater(waterInput), x, y);
            }
        }

        List<PlantInput> plantInputs = simulationInput.getTerritorySectionParams().getPlants();
        for (PlantInput plantInput : plantInputs) {
            List<PairInput> sections = plantInput.getSections();
            for (PairInput section : sections) {
                int x = section.getX();
                int y = section.getY();
                simMap.addEntity(getSpecificPlant(plantInput), x, y);
            }
        }

        List<AnimalInput> animalInputs = simulationInput.getTerritorySectionParams().getAnimals();
        for (AnimalInput animalInput : animalInputs) {
            List<PairInput> sections = animalInput.getSections();
            for (PairInput section : sections) {
                int x = section.getX();
                int y = section.getY();
                simMap.addEntity(getSpecificAnimal(animalInput), x, y);
            }
        }
    }

    private Soil getSpecificSoil(final SoilInput soilInput) {
        String type = soilInput.getType();
        String name = soilInput.getName();
        double mass = soilInput.getMass();
        double nitrogen = soilInput.getNitrogen();
        double waterRetention = soilInput.getWaterRetention();
        double soilpH = soilInput.getSoilpH();
        double organicMatter = soilInput.getOrganicMatter();
        double leafLitter = soilInput.getLeafLitter();
        double waterLogging = soilInput.getWaterLogging();
        double permafrostDepth = soilInput.getPermafrostDepth();
        double rootDensity = soilInput.getRootDensity();
        double salinity = soilInput.getSalinity();

        return switch (type) {
            case "ForestSoil" -> new ForestSoil(name, mass, type, nitrogen,
                    waterRetention, soilpH, organicMatter, leafLitter);
            case "SwampSoil" -> new SwampSoil(name, mass, type, nitrogen,
                    waterRetention, soilpH, organicMatter, waterLogging);
            case "DesertSoil" -> new DesertSoil(name, mass, type, nitrogen,
                    waterRetention, soilpH, organicMatter, salinity);
            case "GrasslandSoil" -> new GrasslandSoil(name, mass, type, nitrogen,
                    waterRetention, soilpH, organicMatter, rootDensity);
            case "TundraSoil" -> new TundraSoil(name, mass, type, nitrogen,
                    waterRetention, soilpH, organicMatter, permafrostDepth);
            default -> null;
        };
    }

    private Air getSpecificAir(final AirInput airInput) {
        String type = airInput.getType();
        String name = airInput.getName();
        double mass = airInput.getMass();
        double humidity = airInput.getHumidity();
        double temperature = airInput.getTemperature();
        double oxygenLevel = airInput.getOxygenLevel();
        double dustParticles = airInput.getDustParticles();
        double altitude = airInput.getAltitude();
        double pollenLevel = airInput.getPollenLevel();
        double co2Level = airInput.getCo2Level();
        double iceCrystalConcentration = airInput.getIceCrystalConcentration();

        return switch (type) {
            case "DesertAir" -> new DesertAir(name, mass, type, humidity,
                    temperature, oxygenLevel, dustParticles);
            case "MountainAir" -> new MountainAir(name, mass, type, humidity,
                    temperature, oxygenLevel, altitude);
            case "PolarAir" -> new PolarAir(name, mass, type, humidity,
                    temperature, oxygenLevel, iceCrystalConcentration);
            case "TropicalAir" -> new TropicalAir(name, mass, type, humidity,
                    temperature, oxygenLevel, co2Level);
            case "TemperateAir" -> new TemperateAir(name, mass, type, humidity,
                    temperature, oxygenLevel, pollenLevel);
            default -> null;
        };
    }

    private Animal getSpecificAnimal(final AnimalInput animalInput) {
        String type = animalInput.getType();
        String name = animalInput.getName();
        double mass = animalInput.getMass();

        return switch (type) {
            case "Carnivores" -> new Carnivores(name, mass, type);
            case "Herbivores" -> new Herbivores(name, mass, type);
            case "Omnivores" -> new Omnivores(name, mass, type);
            case "Detritivores" -> new Detritivores(name, mass, type);
            case "Parasites" -> new Parasites(name, mass, type);
            default -> null;
        };
    }

    private Plant getSpecificPlant(final PlantInput plantInput) {
        String type = plantInput.getType();
        String name = plantInput.getName();
        double mass = plantInput.getMass();

        return switch (type) {
            case "Algae" -> new Algae(name, mass, type);
            case "Ferns" -> new Ferns(name, mass, type);
            case "FloweringPlants" -> new FloweringPlants(name, mass, type);
            case "GymnospermsPlants" -> new GymnospermsPlants(name, mass, type);
            case "Mosses" -> new Mosses(name, mass, type);
            default -> null;
        };
    }

    private Water getWater(final WaterInput waterInput) {
        String name = waterInput.getName();
        String type = waterInput.getType();
        double mass = waterInput.getMass();
        double salinity = waterInput.getSalinity();
        double pH = waterInput.getPH();
        double purity = waterInput.getPurity();
        double turbidity = waterInput.getTurbidity();
        double contaminantIndex = waterInput.getContaminantIndex();
        boolean isFrozen = waterInput.isFrozen();

        return new Water(name, mass, type, salinity, pH, purity, turbidity,
                contaminantIndex, isFrozen);
    }
}

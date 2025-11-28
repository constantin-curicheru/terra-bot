package main;

import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import entities.Air.*;
import entities.Animals.*;
import entities.Plant.*;
import entities.Soil.*;
import entities.Water;
import fileio.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Simulation {
    private boolean is_started;
    private SimMap simMap;
    private Robot robot;
    private int resumingTimestamp = 0;
    private int weatherChangeTimestamp = 0;
    private boolean isWeatherChanged = false;
    private int currentTimestamp = 1;
    SimulationInput simulationInput;


    public boolean isSimulationStarted() {
        return is_started;
    }

    public void changeWeather(CommandInput commandInput) {
        weatherChangeTimestamp = currentTimestamp + 2;
        simMap.changeWeather(commandInput);
        isWeatherChanged = true;
    }

    // Updating entities in the map
    public void updateSimulation() {
        if (isWeatherChanged && currentTimestamp >= weatherChangeTimestamp) {
            simMap.resetWeather();
        }
        if (currentTimestamp % 2 == 0) {
            simMap.updateAnimals();
        }
        simMap.updateInteractions(currentTimestamp);
    }

    // Reading JSON input and running commands
    public void executeSimulations(InputLoader input, ArrayNode result) {
        ArrayList<SimulationInput> simulations = input.getSimulations();
        simulationInput = simulations.getFirst();
        ArrayList<CommandInput> commands = input.getCommands();
        CommandRunner commandRunner = new CommandRunner();

        for (CommandInput command : commands) {
            ObjectNode objectNode = commandRunner.run(command, this, robot);
            result.add(objectNode);
        }
    }

    public void startSimulation() {
        is_started = true;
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
                simMap.add_entity(getSpecificAir(airInput), x, y);
            }
        }

        List<SoilInput> SoilInputs = simulationInput.getTerritorySectionParams().getSoil();
        for (SoilInput soilInput : SoilInputs) {
            List<PairInput> sections = soilInput.getSections();
            for (PairInput section : sections) {
                int x = section.getX();
                int y = section.getY();
                simMap.add_entity(getSpecificSoil(soilInput), x, y);
            }
        }

        List<WaterInput> waterInputs = simulationInput.getTerritorySectionParams().getWater();
        for (WaterInput waterInput : waterInputs) {
            List<PairInput> sections = waterInput.getSections();
            for (PairInput section : sections) {
                int x = section.getX();
                int y = section.getY();
                simMap.add_entity(getWater(waterInput), x, y);
            }
        }

        List<PlantInput> plantInputs = simulationInput.getTerritorySectionParams().getPlants();
        for (PlantInput plantInput : plantInputs) {
            List<PairInput> sections = plantInput.getSections();
            for (PairInput section : sections) {
                int x = section.getX();
                int y = section.getY();
                simMap.add_entity(getSpecificPlant(plantInput), x, y);
            }
        }

        List<AnimalInput> animalInputs = simulationInput.getTerritorySectionParams().getAnimals();
        for (AnimalInput animalInput : animalInputs) {
            List<PairInput> sections = animalInput.getSections();
            for (PairInput section : sections) {
                int x = section.getX();
                int y = section.getY();
                simMap.add_entity(getSpecificAnimal(animalInput), x, y);
            }
        }
    }

    public void endSimulation() {
        is_started = false;
        simMap = null;
        robot = null;
    }

    private Soil getSpecificSoil(SoilInput soilInput) {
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
            case "ForestSoil" -> new ForestSoil(name, mass, type, nitrogen, waterRetention, soilpH, organicMatter, leafLitter);
            case "SwampSoil" -> new SwampSoil(name, mass, type, nitrogen, waterRetention, soilpH, organicMatter, waterLogging);
            case "DesertSoil" -> new DesertSoil(name, mass, type, nitrogen, waterRetention, soilpH, organicMatter, salinity);
            case "GrasslandSoil" -> new GrasslandSoil(name, mass, type, nitrogen, waterRetention, soilpH, organicMatter, rootDensity);
            case "TundraSoil" -> new TundraSoil(name, mass, type, nitrogen, waterRetention, soilpH, organicMatter, permafrostDepth);
            default -> null;
        };
    }

    private Air getSpecificAir(AirInput airInput) {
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
            case "DesertAir" -> new DesertAir(name, mass, type, humidity, temperature, oxygenLevel, dustParticles);
            case "MountainAir" -> new MountainAir(name, mass, type, humidity, temperature, oxygenLevel, altitude);
            case "PolarAir" -> new PolarAir(name, mass, type, humidity, temperature, oxygenLevel, iceCrystalConcentration);
            case "TropicalAir" -> new TropicalAir(name, mass, type, humidity, temperature, oxygenLevel, co2Level);
            case "TemperateAir" -> new TemperateAir(name, mass, type, humidity, temperature, oxygenLevel, pollenLevel);
            default -> null;
        };
    }

    private Animal getSpecificAnimal(AnimalInput animalInput) {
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

    private Plant getSpecificPlant(PlantInput plantInput) {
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

    private Water getWater(WaterInput waterInput) {
        String name = waterInput.getName();
        String type = waterInput.getType();
        double mass = waterInput.getMass();
        double salinity = waterInput.getSalinity();
        double pH = waterInput.getPH();
        double purity = waterInput.getPurity();
        double turbidity = waterInput.getTurbidity();
        double contaminantIndex = waterInput.getContaminantIndex();
        boolean isFrozen = waterInput.isFrozen();

        return new Water(name, mass, type, salinity, pH, purity, turbidity, contaminantIndex, isFrozen);
    }
}

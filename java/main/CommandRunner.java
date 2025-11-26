package main;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import entities.Air.*;
import entities.Animals.Animal;
import entities.Plant.Plant;
import entities.Soil.*;
import entities.Water;
import fileio.CommandInput;
import fileio.SimulationInput;

import java.util.List;
import java.util.Objects;

public class CommandRunner {
    private final ObjectMapper objectMapper = new ObjectMapper();
    public ObjectNode run(CommandInput command, Simulation simulation, Robot robot) {
        ObjectNode result = objectMapper.createObjectNode();
        simulation.setCurrentTimestamp(command.getTimestamp());
        // Putting command name to result
        result.put("command", command.getCommand());

        // Starting simulation if asked
        if (Objects.equals(command.getCommand(), "startSimulation")) {
            simulation.startSimulation();
            result.put("message", "Simulation has started.");
            result.put("timestamp", command.getTimestamp());
            return result;
        }

        // Checking if simulation is started before running any command
        if (!simulation.isSimulationStarted()) {
            result.put("message", "ERROR: Simulation not started. Cannot perform action");
            result.put("timestamp", command.getTimestamp());
            return result;
        }

        //Checking if the battery is charging
        if (command.getTimestamp() < simulation.getResumingTimestamp()) {
            result.put("message", "ERROR: Robot still charging. Cannot perform action");
            result.put("timestamp", command.getTimestamp());
            return result;
        }

        // Updating simulation
        simulation.updateSimulation();

        // Running command
        switch (command.getCommand()) {
            case "endSimulation":
                simulation.endSimulation();
                result.put("message", "Simulation has ended.");
                break;
            case "printEnvConditions":
                ObjectNode envConditions = printEnvConditions(simulation, robot);
                result.set("output", envConditions);
                break;
            case "printMap":
                ArrayNode map = printMap(simulation);
                result.set("output", map);
                break;
            case "moveRobot":
                String robotResponse = robot.moveRobot(simulation);
                result.put("message", robotResponse);
                break;
            case "getEnergyStatus":
                String energyStatus = "TerraBot has " + robot.getEnergyPoints() + " energy points left.";
                result.put("message", energyStatus);
                break;
            case "rechargeBattery":
                simulation.setResumingTimestamp(command.getTimestamp() + command.getTimeToCharge());
                robot.setEnergyPoints(robot.getEnergyPoints() + command.getTimeToCharge());
                result.put("message", "Robot battery is charging.");
                break;
            case "changeWeatherConditions":
                simulation.changeWeather(command, command.getTimestamp());
                result.put("message", "The weather has changed.");
                break;
        }

        // Putting timestamp to result
        result.put("timestamp", command.getTimestamp());

        return result;
    }

    private ArrayNode printMap(Simulation simulation) {
        Map map = simulation.getMap();
        ArrayNode result = objectMapper.createArrayNode();
        for (int j = 0; j < map.getY_max(); j++) {
            for (int i = 0; i < map.getX_max(); i++) {
                ObjectNode squareNode = objectMapper.createObjectNode();
                Square square = map.get_square(i, j);
                squareNode.putArray("section").add(i).add(j);
                squareNode.put("totalNrOfObjects", getNrObjects(square));
                squareNode.put("airQuality", square.getAir().getAirQuality());
                squareNode.put("soilQuality", square.getSoil().getSoilQuality());
                result.add(squareNode);
            }
        }
        return result;
    }

    private int getNrObjects (Square square) {
        int nrOfObjects = 0;
        if (square.getWater() != null) nrOfObjects++;
        if (square.getPlants() != null) nrOfObjects += square.getPlants().size();
        if (square.getAnimals() != null) nrOfObjects += square.getAnimals().size();
        return nrOfObjects;
    }

    private ObjectNode printEnvConditions(Simulation simulation, Robot robot) {
        ObjectNode result = objectMapper.createObjectNode();
        int x = robot.getX();
        int y = robot.getY();
        printSoil(result, simulation.getMap().get_square(x, y).getSoil());
        printPlants(result, simulation.getMap().get_square(x, y).getPlants());
        printAnimals(result, simulation.getMap().get_square(x, y).getAnimals());
        printWater(result, simulation.getMap().get_square(x, y).getWater());
        printAir(result, simulation.getMap().get_square(x, y).getAir());
        return result;
    }

    private void printPlants(ObjectNode result, List<Plant> plants) {
        if (plants == null || plants.isEmpty()) {
            return;
        }

        for (Plant plant : plants) {
            ObjectNode plantNode = objectMapper.createObjectNode();
            plantNode.put("type", plant.getType());
            plantNode.put("name", plant.getName());
            plantNode.put("mass", plant.getMass());
            result.set("plants", plantNode);
        }
    }

    private void printAnimals(ObjectNode result, List<Animal> animals) {
        if (animals == null || animals.isEmpty()) {
            return;
        }

        for (Animal animal : animals) {
            ObjectNode animalNode = objectMapper.createObjectNode();
            animalNode.put("type", animal.getType());
            animalNode.put("name", animal.getName());
            animalNode.put("mass", animal.getMass());
            result.set("animals", animalNode);
        }
    }

    private void printWater(ObjectNode result, Water water) {
        if (water == null) {
            return;
        }

        ObjectNode waterNode = objectMapper.createObjectNode();
        waterNode.put("type", water.getType());
        waterNode.put("name", water.getName());
        waterNode.put("mass", water.getMass());
        result.set("water", waterNode);
    }

    private void printAir(ObjectNode result, Air air) {
        if (air == null) {
            return;
        }
        ObjectNode airNode = objectMapper.createObjectNode();
        airNode.put("type", air.getType());
        airNode.put("name", air.getName());
        airNode.put("mass", air.getMass());
        airNode.put("humidity", air.getHumidity());
        airNode.put("temperature", air.getTemperature());
        airNode.put("oxygenLevel", air.getOxygenLevel());
        airNode.put("airQuality", air.airQualityScore());

        if (air instanceof TropicalAir) {
            airNode.put("co2Level", ((TropicalAir) air).getCo2Level());
        } else if (air instanceof PolarAir) {
            airNode.put("iceCrystalConcentration", ((PolarAir) air).getIceCrystalConcentration());
        } else if (air instanceof TemperateAir) {
            airNode.put("pollenLevel", ((TemperateAir) air).getPollenLevel());
        } else if (air instanceof DesertAir) {
            airNode.put("desertStorm", ((DesertAir) air).isStorm());
        } else if (air instanceof MountainAir) {
            airNode.put("altitude", ((MountainAir) air).getAltitude());
        }
        result.set("air", airNode);
    }

    private void printSoil(ObjectNode result, Soil soil) {
        if (soil == null) {
            return;
        }
        ObjectNode soilNode = objectMapper.createObjectNode();
        soilNode.put("type", soil.getType());
        soilNode.put("name", soil.getName());
        soilNode.put("mass", soil.getMass());
        soilNode.put("nitrogen", soil.getNitrogen());
        soilNode.put("waterRetention", soil.getWaterRetention());
        soilNode.put("soilpH", soil.getSoilpH());
        soilNode.put("organicMatter", soil.getOrganicMatter());
        soilNode.put("soilQuality", soil.soil_quality());
        if (soil instanceof ForestSoil) {
            soilNode.put("leafLitter", ((ForestSoil) soil).getLeafLitter());
        } else if (soil instanceof SwampSoil) {
            soilNode.put("waterLogging", ((SwampSoil) soil).getWaterLogging());
        } else if (soil instanceof DesertSoil) {
            soilNode.put("salinity", ((DesertSoil) soil).getSalinity());
        } else if (soil instanceof GrasslandSoil) {
            soilNode.put("rootDensity", ((GrasslandSoil) soil).getRootDensity());
        } else if (soil instanceof TundraSoil) {
            soilNode.put("permafrostDepth", ((TundraSoil) soil).getPermafrostDepth());
        }
        result.set("soil", soilNode);
    }
}

package main;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import entities.Air.*;
import entities.Animals.Animal;
import entities.Plant.Plant;
import entities.Soil.*;
import entities.Water;

import java.util.List;

public class PrintEnvConditions {
    private final ObjectMapper objectMapper = new ObjectMapper();
    public ObjectNode runCommand(Simulation simulation, Robot robot) {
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

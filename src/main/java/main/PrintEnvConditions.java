package main;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import entities.Air.Air;
import entities.Air.DesertAir;
import entities.Air.MountainAir;
import entities.Air.PolarAir;
import entities.Air.TemperateAir;
import entities.Air.TropicalAir;
import entities.Animals.Animal;
import entities.Plant.Plant;
import entities.Soil.DesertSoil;
import entities.Soil.ForestSoil;
import entities.Soil.GrasslandSoil;
import entities.Soil.Soil;
import entities.Soil.SwampSoil;
import entities.Soil.TundraSoil;
import entities.Water;

public class PrintEnvConditions {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final ObjectNode result = objectMapper.createObjectNode();

    /**
     * Executes the print environment conditions command.
     * Collects data on Soil, Plants, Animals, Water, and Air at the robot's coordinates.
     *
     * @param simulation The current simulation instance.
     * @param robot      The robot whose location is being queried.
     * @return An ObjectNode containing the detailed environment report.
     */
    public ObjectNode runCommand(final Simulation simulation, final Robot robot) {
        int x = robot.getX();
        int y = robot.getY();
        printSoil(simulation.getSimMap().getSquare(x, y).getSoil());
        printPlants(simulation.getSimMap().getSquare(x, y).getPlant());
        printAnimals(simulation.getSimMap().getSquare(x, y).getAnimal());
        printWater(simulation.getSimMap().getSquare(x, y).getWater());
        printAir(simulation.getSimMap().getSquare(x, y).getAir());
        return result;
    }

    private void printPlants(final Plant plant) {
        if (plant == null) {
            return;
        }

        ObjectNode plantNode = objectMapper.createObjectNode();
        plantNode.put("type", plant.getType());
        plantNode.put("name", plant.getName());
        plantNode.put("mass", plant.getMass());
        result.set("plants", plantNode);
    }

    private void printAnimals(final Animal animal) {
        if (animal == null) {
            return;
        }

        ObjectNode animalNode = objectMapper.createObjectNode();
        animalNode.put("type", animal.getType());
        animalNode.put("name", animal.getName());
        animalNode.put("mass", animal.getMass());
        result.set("animals", animalNode);
    }

    private void printWater(final Water water) {
        if (water == null) {
            return;
        }

        ObjectNode waterNode = objectMapper.createObjectNode();
        waterNode.put("type", water.getType());
        waterNode.put("name", water.getName());
        waterNode.put("mass", water.getMass());
        result.set("water", waterNode);
    }

    private void printAir(final Air air) {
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

    private void printSoil(final Soil soil) {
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
        soilNode.put("soilQuality", soil.soilQuality());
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

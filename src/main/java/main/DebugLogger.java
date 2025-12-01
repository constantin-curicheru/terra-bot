package main;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import entities.Air.Air;
import entities.Air.DesertAir;
import entities.Air.MountainAir;
import entities.Air.PolarAir;
import entities.Air.TemperateAir;
import entities.Air.TropicalAir;
import entities.Animals.Animal;
import entities.Entity;
import entities.Plant.Plant;
import entities.Soil.DesertSoil;
import entities.Soil.ForestSoil;
import entities.Soil.GrasslandSoil;
import entities.Soil.Soil;
import entities.Soil.SwampSoil;
import entities.Soil.TundraSoil;
import entities.Water;
import fileio.CommandInput;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * Utility class for logging simulation state to a JSON file.
 * captures detailed state of all entities including subclasses and dynamic weather.
 */
public final class DebugLogger {

    private final ObjectMapper mapper;
    private static final String DEFAULT_FILE_PATH = "debug.json";

    public DebugLogger() {
        this.mapper = new ObjectMapper();
        this.mapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    /**
     * Clears the existing log file.
     */
    public void clearLog() {
        File file = new File(DEFAULT_FILE_PATH);
        if (file.exists()) {
            file.delete();
        }
    }

    /**
     * Logs the current map state and robot details to the file.
     *
     * @param simulation  The current simulation instance.
     * @param lastCommand The last command executed.
     */
    public void logMapToFile(final Simulation simulation, final CommandInput lastCommand) {
        SimMap map = simulation.getSimMap();
        ObjectNode snapshotNode = mapper.createObjectNode();

        snapshotNode.put("timestamp", simulation.getCurrentTimestamp());
        snapshotNode.put("command_str", formatCommand(lastCommand));

        // --- LOG ROBOT STATS ---
        if (simulation.getRobot() != null) {
            snapshotNode.set("robot", logRobotDetails(simulation.getRobot()));
        }

        ArrayNode mapArray = mapper.createArrayNode();

        for (int j = 0; j < map.getYMax(); j++) {
            for (int i = 0; i < map.getXMax(); i++) {
                Square square = map.getSquare(i, j);
                ObjectNode squareNode = mapper.createObjectNode();

                squareNode.putArray("section").add(i).add(j);
                squareNode.put("total_difficulty_score", square.getScore());

                addSoilDetails(squareNode, square.getSoil());
                addAirDetails(squareNode, square.getAir());
                addWaterDetails(squareNode, square.getWater());
                addPlantsDetails(squareNode, square.getPlant());
                addAnimalsDetails(squareNode, square.getAnimal());

                mapArray.add(squareNode);
            }
        }

        snapshotNode.set("map_snapshot", mapArray);
        appendToFile(snapshotNode, DEFAULT_FILE_PATH);
    }

    // --- ROBOT LOGGING ---
    private ObjectNode logRobotDetails(final Robot robot) {
        ObjectNode node = mapper.createObjectNode();
        node.put("energy", robot.getEnergyPoints());
        node.put("x", robot.getX());
        node.put("y", robot.getY());

        // Log Inventory
        ArrayNode invArray = mapper.createArrayNode();
        if (robot.getInventory() != null) {
            for (Map.Entry<String, List<Entity>> entry : robot.getInventory().entrySet()) {
                ObjectNode itemNode = mapper.createObjectNode();
                itemNode.put("name", entry.getKey());
                itemNode.put("count", entry.getValue().size());
                invArray.add(itemNode);
            }
        }
        node.set("inventory", invArray);

        // Log Knowledge Base
        ArrayNode dbArray = mapper.createArrayNode();
        if (robot.getDatabase() != null) {
            for (Map.Entry<String, List<String>> entry : robot.getDatabase().entrySet()) {
                ObjectNode factNode = mapper.createObjectNode();
                factNode.put("entity", entry.getKey());
                factNode.put("facts_count", entry.getValue().size());
                ArrayNode factsList = mapper.createArrayNode();
                entry.getValue().forEach(factsList::add);
                factNode.set("known_facts", factsList);
                dbArray.add(factNode);
            }
        }
        node.set("database", dbArray);

        return node;
    }

    private void appendToFile(final ObjectNode node, final String filePath) {
        try {
            File file = new File(filePath);
            ArrayNode historyArray;

            if (file.exists() && file.length() > 0) {
                try {
                    JsonNode existingRoot = mapper.readTree(file);
                    historyArray = existingRoot.isArray()
                            ? (ArrayNode) existingRoot
                            : mapper.createArrayNode();
                } catch (IOException e) {
                    historyArray = mapper.createArrayNode();
                }
            } else {
                historyArray = mapper.createArrayNode();
            }

            historyArray.add(node);

            if (file.getParentFile() != null) {
                file.getParentFile().mkdirs();
            }
            mapper.writeValue(file, historyArray);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private String formatCommand(final CommandInput cmd) {
        if (cmd == null) {
            return "Initial State";
        }
        String str = cmd.getCommand();
        if (cmd.getDirection() != null) {
            str += " (" + cmd.getDirection() + ")";
        }
        if (cmd.getSubject() != null) {
            str += " (" + cmd.getSubject() + ")";
        }
        if (cmd.getImprovementType() != null) {
            str += " (" + cmd.getImprovementType() + ")";
        }
        return str;
    }

    // --- ENTITY LOGGING ---

    private void addSoilDetails(final ObjectNode parentNode, final Soil soil) {
        if (soil == null) {
            return;
        }
        ObjectNode node = mapper.createObjectNode();
        // Base properties
        node.put("type", soil.getClass().getSimpleName());
        node.put("name", soil.getName());
        node.put("mass", soil.getMass());
        node.put("nitrogen", soil.getNitrogen());
        node.put("waterRetention", soil.getWaterRetention());
        node.put("soilpH", soil.getSoilpH());
        node.put("organicMatter", soil.getOrganicMatter());

        // Calculated Scores
        node.put("quality_score", soil.soilQuality());
        node.put("quality_rating", soil.getSoilQuality());
        node.put("blocking_factor", soil.soilBlock());

        // Subclass Specifics
        if (soil instanceof ForestSoil) {
            node.put("leafLitter", ((ForestSoil) soil).getLeafLitter());
        } else if (soil instanceof SwampSoil) {
            node.put("waterLogging", ((SwampSoil) soil).getWaterLogging());
        } else if (soil instanceof DesertSoil) {
            node.put("salinity", ((DesertSoil) soil).getSalinity());
        } else if (soil instanceof GrasslandSoil) {
            node.put("rootDensity", ((GrasslandSoil) soil).getRootDensity());
        } else if (soil instanceof TundraSoil) {
            node.put("permafrostDepth", ((TundraSoil) soil).getPermafrostDepth());
        }

        parentNode.set("soil", node);
    }

    private void addWaterDetails(final ObjectNode parentNode, final Water water) {
        if (water == null) {
            return;
        }
        ObjectNode node = mapper.createObjectNode();
        // Base properties
        node.put("type", water.getClass().getSimpleName());
        node.put("name", water.getName());
        node.put("mass", water.getMass());
        node.put("purity", water.getPurity());
        node.put("salinity", water.getSalinity());
        node.put("turbidity", water.getTurbidity());
        node.put("pH", water.getPH());
        node.put("contaminantIndex", water.getContaminantIndex());
        node.put("isFrozen", water.isFrozen());
        node.put("isScanned", water.isScanned());

        // Calculated Scores
        node.put("quality_score", water.waterQuality());
        node.put("quality_rating", water.getWaterQuality());

        parentNode.set("water", node);
    }

    private void addAirDetails(final ObjectNode parentNode, final Air air) {
        if (air == null) {
            return;
        }
        ObjectNode node = mapper.createObjectNode();
        // Base properties
        node.put("type", air.getClass().getSimpleName());
        node.put("name", air.getName());
        node.put("mass", air.getMass());
        node.put("humidity", air.getHumidity());
        node.put("temperature", air.getTemperature());
        node.put("oxygenLevel", air.getOxygenLevel());

        // Calculated Scores
        node.put("quality_score", air.airQualityScore());
        node.put("quality_rating", air.getAirQuality());
        node.put("toxicity_score", air.airToxicity());
        node.put("is_toxic", air.isAirToxic());

        // Subclass Specifics & Weather Conditions
        if (air instanceof TropicalAir) {
            TropicalAir tropical = (TropicalAir) air;
            node.put("co2Level", tropical.getCo2Level());
            // Weather
            node.put("weather_rainfall", tropical.getRainfall());
        } else if (air instanceof PolarAir) {
            PolarAir polar = (PolarAir) air;
            node.put("iceCrystalConcentration", polar.getIceCrystalConcentration());
            // Weather
            node.put("weather_windSpeed", polar.getWindSpeed());
        } else if (air instanceof TemperateAir) {
            TemperateAir temperate = (TemperateAir) air;
            node.put("pollenLevel", temperate.getPollenLevel());
            // Weather
            node.put("weather_isSpring", temperate.isSpring());
        } else if (air instanceof DesertAir) {
            DesertAir desert = (DesertAir) air;
            node.put("dustParticles", desert.getDustParticles());
            // Weather
            node.put("weather_isStorm", desert.isStorm());
        } else if (air instanceof MountainAir) {
            MountainAir mountain = (MountainAir) air;
            node.put("altitude", mountain.getAltitude());
            // Weather
            node.put("weather_peopleHiking", mountain.getPeopleHiking());
        }

        parentNode.set("air", node);
    }

    private void addPlantsDetails(final ObjectNode parentNode, final Plant plant) {
        if (plant == null) {
            return;
        }
        ArrayNode arr = mapper.createArrayNode();
        ObjectNode node = mapper.createObjectNode();
        node.put("type", plant.getClass().getSimpleName());
        node.put("name", plant.getName());
        node.put("mass", plant.getMass());
        node.put("isScanned", plant.isScanned());
        node.put("growth_level", plant.getGrowthLevel());
        node.put("isDead", plant.isDead());

        // Scores
        node.put("oxygen_production", plant.calculateTotalOxygen());
        node.put("blocking_factor", plant.plantBlocking());

        arr.add(node);
        parentNode.set("plants", arr);
    }

    private void addAnimalsDetails(final ObjectNode parentNode, final Animal animal) {
        if (animal == null) {
            return;
        }
        ArrayNode arr = mapper.createArrayNode();
        ObjectNode node = mapper.createObjectNode();
        node.put("type", animal.getClass().getSimpleName());
        node.put("name", animal.getName());
        node.put("mass", animal.getMass());
        node.put("isScanned", animal.isScanned());

        // Scores
        node.put("attack_probability", animal.animalPossibilityToAttack());
        node.put("attack_damage", animal.animalAttack());
        node.put("fecal_mass", animal.getFecalOrganicMass());
        node.put("last_ate_turn", animal.getAteTimestamp());

        if (animal.getState() != null) {
            node.put("state", animal.getState().toString());
        }

        arr.add(node);
        parentNode.set("animals", arr);
    }
}

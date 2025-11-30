package main;

import com.fasterxml.jackson.databind.node.ObjectNode;
import fileio.CommandInput;

import java.util.List;

public class ImproveEnvironment {
    private static final int ENERGY_COST = 10;
    private static final double OXYGEN_BOOST = 0.3;
    private static final double ORGANIC_BOOST = 0.3;
    private static final double HUMIDITY_BOOST = 0.2;
    private static final double RETENTION_BOOST = 0.2;

    private final Square square;
    private final Robot robot;
    private final ObjectNode result;
    private final CommandInput commandInput;

    public ImproveEnvironment(final Simulation simulation, final CommandInput commandInput,
                              final ObjectNode result) {
        this.commandInput = commandInput;
        this.robot = simulation.getRobot();
        this.square = simulation.getSimMap().getSquare(robot.getX(), robot.getY());
        this.result = result;
    }

    /**
     * Executes the logic to improve the environment based on the improvement type.
     * Checks for energy, inventory, and knowledge prerequisites before applying changes.
     */
    public void runCommand() {
        if (robot.getEnergyPoints() < ENERGY_COST) {
            result.put("message", "ERROR: Not enough battery left. Cannot perform action");
            return;
        }

        String improvement = commandInput.getImprovementType();
        String type = commandInput.getType();
        String name = commandInput.getName();

        // Checking if the subject was scanned
        if (!robot.getInventory().containsKey(name) || robot.getInventory().get(name).isEmpty()) {
            result.put("message", "ERROR: Subject not yet saved. Cannot perform action");
            return;
        }
        // Checking if fact for improving was saved in the database
        List<String> facts = robot.getDatabase().get(name);
        if (facts == null) {
            result.put("message", "ERROR: Fact not yet saved. Cannot perform action");
            return;
        }
        boolean hasFactSaved = false;
        for (String fact : facts) {
            if (fact.contains("Method to")) {
                hasFactSaved = true;
                break;
            }
        }
        if (!hasFactSaved) {
            result.put("message", "ERROR: Fact not yet saved. Cannot perform action");
            return;
        }

        switch (improvement) {
            case "plantVegetation":
                plantVegetation(name);
                break;
            case "fertilizeSoil":
                fertilizeSoil(name);
                break;
            case "increaseHumidity":
                increaseHumidity(name);
                break;
            case "increaseMoisture":
                increaseMoisture(name);
                break;
            default:
                break;
        }
        robot.discharge(ENERGY_COST);
    }

    private void plantVegetation(final String name) {
        square.getAir().incOxygenLevel(OXYGEN_BOOST);
        String output = "The " + name + " was planted successfully.";
        result.put("message", output);
        robot.getInventory().get(name).removeFirst();

    }
    private void fertilizeSoil(final String name) {
        square.getSoil().incOrganicMatter(ORGANIC_BOOST);
        String output = "The soil was successfully fertilized using " + name;
        result.put("message", output);
    }
    private void increaseHumidity(final String name) {
        square.getAir().incHumidity(HUMIDITY_BOOST);
        String output = "The humidity was successfully increased using " + name;
        result.put("message", output);
    }
    private void increaseMoisture(final String name) {
        square.getSoil().incWaterRetention(RETENTION_BOOST);
        String output = "The moisture was successfully increased using " + name;
        result.put("message", output);
    }
}

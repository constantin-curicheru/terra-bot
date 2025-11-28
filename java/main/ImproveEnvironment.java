package main;

import com.fasterxml.jackson.databind.node.ObjectNode;
import fileio.CommandInput;

import java.util.List;

public class ImproveEnvironment {
    private final Square square;
    private final Robot robot;
    private final ObjectNode result;
    private final CommandInput commandInput;

    public ImproveEnvironment(Simulation simulation, CommandInput commandInput, ObjectNode result) {
        this.commandInput = commandInput;
        this.robot = simulation.getRobot();
        this.square = simulation.getSimMap().get_square(robot.getX(), robot.getY());
        this.result = result;
    }

    public void runCommand() {
        if (robot.getEnergyPoints() < 10) {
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
        }
        robot.discharge(10);
    }

    private void plantVegetation(String name) {
        square.getAir().incOxygenLevel(0.3);
        String output = "The " + name + " was planted successfully.";
        result.put("message", output);
        robot.getInventory().get(name).removeFirst();

    }
    private void fertilizeSoil(String name) {
        square.getSoil().incOrganicMatter(0.3);
        String output = "The soil was successfully fertilized using " + name;
        result.put("message", output);
    }
    private void increaseHumidity(String name) {
        square.getAir().incHumidity(0.2);
        String output = "The humidity was successfully increased using " + name;
        result.put("message", output);
    }
    private void increaseMoisture(String name) {
        square.getSoil().incWaterRetention(0.2);
        String output = "The moisture was successfully increased using " + name;
        result.put("message", output);
    }
}

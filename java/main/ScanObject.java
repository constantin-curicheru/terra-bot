package main;

import com.fasterxml.jackson.databind.node.ObjectNode;
import fileio.CommandInput;

import java.util.Objects;

public class ScanObject {
    private static final int SCAN_ENERGY_COST = 7;

    /**
     * Executes the scan command. Checks if the robot has enough energy, identifies
     * the object type based on input properties, and updates the inventory and energy.
     *
     * @param commandInput The input containing sensory data (color, smell, sound).
     * @param simulation   The current simulation instance.
     * @param result       The JSON node to store the operation result.
     */
    public void runCommand(final CommandInput commandInput,
                           final Simulation simulation, final ObjectNode result) {
        Robot robot = simulation.getRobot();
        SimMap simMap = simulation.getSimMap();
        Square square = simMap.getSquare(robot.getX(), robot.getY());
        String color = commandInput.getColor();
        String smell = commandInput.getSmell();
        String sound = commandInput.getSound();

        if (robot.getEnergyPoints() < SCAN_ENERGY_COST) {
            result.put("message", "ERROR: Not enough energy to perform action");
            return;
        }

        // Searching for which object and if found discharging the battery
        if (!Objects.equals(color, "none") && !Objects.equals(smell, "none")
                && !Objects.equals(sound, "none")) {
            // animal
            if (square.hasAnimal()) {
                result.put("message", "The scanned object is an animal.");
                square.getAnimal().scan();
                square.getAnimal().setScannedTimestamp(commandInput.getTimestamp());
                robot.addEntityToInventory(square.getAnimal());
                robot.discharge(SCAN_ENERGY_COST);
            } else {
                result.put("message", "ERROR: Object not found. Cannot perform action");
            }
        } else if (!Objects.equals(color, "none") && !Objects.equals(smell, "none")) {
            // plant
            if (square.hasPlant()) {
                result.put("message", "The scanned object is a plant.");
                square.getPlant().scan();
                square.getPlant().setScannedTimestamp(commandInput.getTimestamp());
                robot.addEntityToInventory(square.getPlant());
                robot.discharge(SCAN_ENERGY_COST);
            } else {
                result.put("message", "ERROR: Object not found. Cannot perform action");
            }
        } else if (Objects.equals(color, "none") && Objects.equals(smell, "none")
                && Objects.equals(sound, "none")) {
            // water
            if (square.hasWater()) {
                result.put("message", "The scanned object is water.");
                square.getWater().scan();
                square.getWater().setScannedTimestamp(commandInput.getTimestamp());
                robot.addEntityToInventory(square.getWater());
                robot.discharge(SCAN_ENERGY_COST);
            } else {
                result.put("message", "ERROR: Object not found. Cannot perform action");
            }
        }

    }
}

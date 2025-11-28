package main;

import com.fasterxml.jackson.databind.node.ObjectNode;
import fileio.CommandInput;

import java.util.Objects;

public class ScanObject {

    public void runCommand(CommandInput commandInput, Simulation simulation, ObjectNode result) {
        Robot robot = simulation.getRobot();
        SimMap simMap = simulation.getSimMap();
        Square square = simMap.get_square(robot.getX(), robot.getY());
        String color = commandInput.getColor();
        String smell = commandInput.getSmell();
        String sound = commandInput.getSound();

        if (robot.getEnergyPoints() < 7) {
            result.put("message", "ERROR: Not enough battery left. Cannot perform action");
            return;
        }

        // Searching for which object and if found discharging the battery
        if (!Objects.equals(color, "none") && !Objects.equals(smell, "none") && !Objects.equals(sound, "none")) {
            // animal
            if (square.hasAnimal()) {
                result.put("message", "The scanned object is an animal.");
                square.getAnimal().scan();
                square.getAnimal().setScannedTimestamp(commandInput.getTimestamp());
                robot.addEntityToInventory(square.getAnimal());
                robot.discharge(7);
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
                robot.discharge(7);
            } else {
                result.put("message", "ERROR: Object not found. Cannot perform action");
            }
        } else if (Objects.equals(color, "none") && Objects.equals(smell, "none") && Objects.equals(sound, "none")){
            // water
            if (square.hasWater()) {
                result.put("message", "The scanned object is water.");
                square.getWater().scan();
                square.getWater().setScannedTimestamp(commandInput.getTimestamp());
                robot.addEntityToInventory(square.getWater());
                robot.discharge(7);
            } else {
                result.put("message", "ERROR: Object not found. Cannot perform action");
            }
        }

    }
}

package main;

import com.fasterxml.jackson.databind.node.ObjectNode;
import fileio.CommandInput;

public class LearnFact {
    public void runCommand(CommandInput commandInput, Simulation simulation, ObjectNode result) {
        Robot robot = simulation.getRobot();
        SimMap map = simulation.getSimMap();

        if (robot.getEnergyPoints() < 3) {
            result.put("message", "ERROR: Not enough battery left. Cannot perform action");
            return;
        }

        String target = commandInput.getComponents();
        if (!robot.getInventory().containsKey(target) || robot.getInventory().get(target).isEmpty()) {
            result.put("message", "ERROR: Subject not yet saved. Cannot perform action");
            return;
        }

        String fact = commandInput.getSubject();
        robot.addFactToDatabase(target, fact);
        result.put("message", "The fact has been successfully saved in the database.");
        robot.discharge(2);
    }
}

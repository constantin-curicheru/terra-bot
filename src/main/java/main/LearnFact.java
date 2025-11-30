package main;

import com.fasterxml.jackson.databind.node.ObjectNode;
import fileio.CommandInput;

public class LearnFact {
    private static final int ENERGY_COST = 2;

    /**
     * Executes the learn fact command.
     *
     * @param commandInput The input containing the target subject and the fact.
     * @param simulation   The current simulation instance.
     * @param result       The JSON node to populate with the command result.
     */
    public void runCommand(final CommandInput commandInput,
            final Simulation simulation, final ObjectNode result) {
        Robot robot = simulation.getRobot();

        if (robot.getEnergyPoints() < ENERGY_COST) {
            result.put("message", "ERROR: Not enough battery left. Cannot perform action");
            return;
        }

        String target = commandInput.getComponents();
        if (!robot.getInventory().containsKey(target)
                || robot.getInventory().get(target).isEmpty()) {
            result.put("message", "ERROR: Subject not yet saved. Cannot perform action");
            return;
        }

        String fact = commandInput.getSubject();
        robot.addFactToDatabase(target, fact);
        result.put("message", "The fact has been successfully saved in the database.");
        robot.discharge(ENERGY_COST);
    }
}

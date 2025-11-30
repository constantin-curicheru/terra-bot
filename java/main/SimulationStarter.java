package main;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import fileio.CommandInput;
import fileio.InputLoader;
import fileio.SimulationInput;

import java.util.ArrayList;

public class SimulationStarter {
    private Simulation currentSimulation;
    private int nrOfSimulation;

    public SimulationStarter() {
        this.nrOfSimulation = 0;
    }

    /**
     * Iterates through the list of commands and executes them.
     * Manages the start and end of individual simulation sessions.
     *
     * @param input  The input loader containing simulation data and commands.
     * @param result The JSON array to store the output of executed commands.
     */
    public void executeSimulations(final InputLoader input, final ArrayNode result) {
        ArrayList<SimulationInput> simulations = input.getSimulations();
        //new DebugLogger().clearLog();

        ArrayList<CommandInput> commands = input.getCommands();
        CommandRunner commandRunner = new CommandRunner();

        for (CommandInput command : commands) {
            if (command.getCommand().equals("startSimulation")) {
                if (currentSimulation != null) {
                    simulationStarted(command, result);
                } else {
                    startSimulation(simulations, command, result);
                }
                continue;
            }
            if (currentSimulation == null) {
                simulationNotStarted(command, result);
                continue;
            }

            if (command.getCommand().equals("endSimulation")) {
                endSimulation(command, result);
                continue;
            }

            ObjectNode objectNode = commandRunner.run(command, this.currentSimulation);
            result.add(objectNode);
        }
    }

    private void startSimulation(final ArrayList<SimulationInput> simulations,
                                 final CommandInput command, final ArrayNode result) {
        ObjectNode node = new ObjectMapper().createObjectNode();
        node.put("command", command.getCommand());
        node.put("message", "Simulation has started.");
        node.put("timestamp", command.getTimestamp());
        result.add(node);

        SimulationInput currentSimulationInput = simulations.get(nrOfSimulation);
        currentSimulation = new Simulation(currentSimulationInput);
        currentSimulation.startSimulation();
        currentSimulation.setCurrentTimestamp(command.getTimestamp());
    }

    private void endSimulation(final CommandInput command, final ArrayNode result) {
        ObjectNode node = new ObjectMapper().createObjectNode();
        node.put("command", command.getCommand());
        node.put("message", "Simulation has ended.");
        node.put("timestamp", command.getTimestamp());
        result.add(node);

        nrOfSimulation++;
        currentSimulation = null;
    }

    private void simulationNotStarted(final CommandInput command, final ArrayNode result) {
        ObjectNode node = new ObjectMapper().createObjectNode();
        node.put("command", command.getCommand());
        node.put("message", "ERROR: Simulation not started. Cannot perform action");
        node.put("timestamp", command.getTimestamp());
        result.add(node);
    }

    private void simulationStarted(final CommandInput command, final ArrayNode result) {
        ObjectNode node = new ObjectMapper().createObjectNode();
        node.put("command", command.getCommand());
        node.put("message", "ERROR: Simulation already started. Cannot perform action");
        node.put("timestamp", command.getTimestamp());
        result.add(node);
    }
}

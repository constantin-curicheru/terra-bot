package main;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import fileio.CommandInput;

import java.util.Objects;

public class CommandRunner {
    public ObjectNode run(CommandInput command, Simulation simulation) {
        ObjectMapper objectMapper = new ObjectMapper();
        ObjectNode result = objectMapper.createObjectNode();

        // Putting command name to result
        result.put("command", command.getCommand());

        // Starting simulation if asked
        if (Objects.equals(command.getCommand(), "startSimulation")) {
            simulation.startSimulation();
            result.put("message", "Simulation has started.");
            result.put("timestamp", command.getTimestamp());
            return result;
        }

        // Checking if simulation is started before running any command
        if (!simulation.isSimulationStarted()) {
            result.put("message", "ERROR: Simulation not started. Cannot perform action");
            result.put("timestamp", command.getTimestamp());
            return result;
        }

        switch (command.getCommand()) {
            case "endSimulation":
                simulation.set_started(false);
                result.put("message", "Simulation has ended.");
                break;
            case "printEnvConditions":
                simulation.printEnvConditions();
                break;
        }

        // Putting timestamp to result
        result.put("timestamp", command.getTimestamp());

        return result;
    }
}

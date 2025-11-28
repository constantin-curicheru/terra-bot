package main;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import fileio.CommandInput;

import java.util.Objects;

public class CommandRunner {
    private final ObjectMapper objectMapper = new ObjectMapper();
    public ObjectNode run(CommandInput command, Simulation simulation, Robot robot) {
        ObjectNode result = objectMapper.createObjectNode();

        // Putting command name to result
        result.put("command", command.getCommand());

        // Starting simulation if asked
        if (Objects.equals(command.getCommand(), "startSimulation")) {
            simulation.startSimulation();
            result.put("message", "Simulation has started.");
            result.put("timestamp", command.getTimestamp());
            simulation.setCurrentTimestamp(command.getTimestamp());
            return result;
        }

        // Checking if simulation is started before running any command
        if (!simulation.isSimulationStarted()) {
            result.put("message", "ERROR: Simulation not started. Cannot perform action");
            result.put("timestamp", command.getTimestamp());
            return result;
        }

        // Checking if there is a difference between timestamps
        int currentTimestamp = simulation.getCurrentTimestamp();
        int commandTimestamp = command.getTimestamp();
        if (commandTimestamp - currentTimestamp > 1) {
            for (int i = currentTimestamp; i < commandTimestamp; i++) {
                simulation.setCurrentTimestamp(i);
                simulation.updateSimulation();
            }
        } else {
            simulation.setCurrentTimestamp(commandTimestamp);
            simulation.updateSimulation();
        }

        //Checking if the battery is charging
        if (command.getTimestamp() < simulation.getResumingTimestamp()) {
            result.put("message", "ERROR: Robot still charging. Cannot perform action");
            result.put("timestamp", command.getTimestamp());
            return result;
        }

        // Running command
        switch (command.getCommand()) {
            case "endSimulation":
                simulation.endSimulation();
                result.put("message", "Simulation has ended.");
                break;
            case "printEnvConditions":
                ObjectNode envConditions = new PrintEnvConditions().runCommand(simulation, robot);
                result.set("output", envConditions);
                break;
            case "printMap":
                ArrayNode map = new PrintMap().runCommand(simulation);
                result.set("output", map);
                break;
            case "moveRobot":
                String robotResponse = robot.moveRobot(simulation);
                result.put("message", robotResponse);
                break;
            case "getEnergyStatus":
                String energyStatus = "TerraBot has " + robot.getEnergyPoints() + " energy points left.";
                result.put("message", energyStatus);
                break;
            case "rechargeBattery":
                simulation.setResumingTimestamp(command.getTimestamp() + command.getTimeToCharge());
                robot.setEnergyPoints(robot.getEnergyPoints() + command.getTimeToCharge());
                result.put("message", "Robot battery is charging.");
                break;
            case "changeWeatherConditions":
                simulation.changeWeather(command);
                result.put("message", "The weather has changed.");
                break;
            case "scanObject":
                new ScanObject().runCommand(command, simulation, result);
                break;
            case "learnFact":
                new LearnFact().runCommand(command, simulation, result);
                break;
            case "printKnowledgeBase":
                ArrayNode knowledgeBase = new printKnowledgeBase().runCommand(simulation);
                result.set("output", knowledgeBase);
                break;
        }

        // Putting timestamp to result
        result.put("timestamp", command.getTimestamp());

        return result;
    }
}

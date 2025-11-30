package main;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import fileio.CommandInput;

public class CommandRunner {
    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Executes a specific command based on the input data.
     *
     * @param command    The command input containing action details and timestamp.
     * @param simulation The current state of the simulation.
     * @return An ObjectNode containing the result of the command execution.
     */
    public ObjectNode run(final CommandInput command, final Simulation simulation) {
        Robot robot = simulation.getRobot();
        ObjectNode result = objectMapper.createObjectNode();

        // Putting command name to result
        result.put("command", command.getCommand());

        // Checking if there is a difference between timestamps
        //DebugLogger logger = new DebugLogger();
        int currentTimestamp = simulation.getCurrentTimestamp();
        int commandTimestamp = command.getTimestamp();

        if (commandTimestamp - currentTimestamp > 1) {
            for (int i = currentTimestamp; i <= commandTimestamp; i++) {
                simulation.setCurrentTimestamp(i);
                simulation.updateSimulation();
                //logger.logMapToFile(simulation, command);
            }
        } else {
            simulation.setCurrentTimestamp(commandTimestamp);
            simulation.updateSimulation();
            System.out.println("Current timestamp: " + simulation.getCurrentTimestamp()
                    + ", command timestamp: " + commandTimestamp);
        }

        //Checking if the battery is charging
        if (command.getTimestamp() < simulation.getResumingTimestamp()) {
            result.put("message", "ERROR: Robot still charging. Cannot perform action");
            result.put("timestamp", command.getTimestamp());
            return result;
        }

        // Running command
        switch (command.getCommand()) {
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
                String energyStatus = "TerraBot has " + robot.getEnergyPoints()
                        + " energy points left.";
                result.put("message", energyStatus);
                break;
            case "rechargeBattery":
                simulation.setResumingTimestamp(command.getTimestamp() + command.getTimeToCharge());
                robot.setEnergyPoints(robot.getEnergyPoints() + command.getTimeToCharge());
                result.put("message", "Robot battery is charging.");
                break;
            case "changeWeatherConditions":
                simulation.changeWeather(command);
                if (simulation.isWeatherChanged()) {
                    result.put("message", "The weather has changed.");
                } else {
                    result.put("message",
                            "ERROR: The weather change does not affect"
                                   + " the environment. Cannot perform action");
                }
                break;
            case "scanObject":
                new ScanObject().runCommand(command, simulation, result);
                break;
            case "learnFact":
                new LearnFact().runCommand(command, simulation, result);
                break;
            case "printKnowledgeBase":
                ArrayNode knowledgeBase = new PrintKnowledgeBase().runCommand(simulation);
                result.set("output", knowledgeBase);
                break;
            case "improveEnvironment":
                new ImproveEnvironment(simulation, command, result).runCommand();
                break;
            default:
                break;
        }

        // Putting timestamp to result
        result.put("timestamp", command.getTimestamp());
        //logger.logMapToFile(simulation, command);

        return result;
    }
}

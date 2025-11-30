package main;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.util.List;
import java.util.Map;

public class PrintKnowledgeBase {
    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Executes the print command.
     *
     * @param simulation The current simulation instance containing the Robot.
     * @return An ArrayNode containing the serialized knowledge base.
     */
    public ArrayNode runCommand(final Simulation simulation) {
        ArrayNode result = objectMapper.createArrayNode();
        Robot robot = simulation.getRobot();
        Map<String, List<String>> database = robot.getDatabase();

        for (Map.Entry<String, List<String>> entry : database.entrySet()) {
            ObjectNode entryNode = objectMapper.createObjectNode();
            entryNode.put("topic", entry.getKey());
            ArrayNode facts = objectMapper.createArrayNode();
            for (String fact : entry.getValue()) {
                facts.add(fact);
            }
            entryNode.set("facts", facts);
            result.add(entryNode);
        }

        return result;
    }
}

package main;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import entities.Entity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class printKnowledgeBase {
    private final ObjectMapper objectMapper = new ObjectMapper();
    public ArrayNode runCommand(Simulation simulation) {
        ArrayNode result = objectMapper.createArrayNode();
        Robot robot = simulation.getRobot();
        Map<String, List<String>> database = robot.getDatabase();
        Map<String, Entity> inventory = robot.getInventory();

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

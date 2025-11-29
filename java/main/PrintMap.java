package main;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class PrintMap {
    private final ObjectMapper objectMapper = new ObjectMapper();
    public ArrayNode runCommand(Simulation simulation) {
        SimMap simMap = simulation.getSimMap();
        ArrayNode result = objectMapper.createArrayNode();

        for (int j = 0; j < simMap.getY_max(); j++) {
            for (int i = 0; i < simMap.getX_max(); i++) {
                ObjectNode squareNode = objectMapper.createObjectNode();
                Square square = simMap.get_square(i, j);
                squareNode.putArray("section").add(i).add(j);
                squareNode.put("totalNrOfObjects", getNrObjects(square));
                squareNode.put("airQuality", square.getAir().getAirQuality());
                squareNode.put("soilQuality", square.getSoil().getSoilQuality());
                result.add(squareNode);
            }
        }
        return result;
    }

    private int getNrObjects (Square square) {
        int nrOfObjects = 0;
        if (square.getWater() != null) nrOfObjects++;
        if (square.getPlant() != null) nrOfObjects++;
        if (square.getAnimal() != null) nrOfObjects++;
        return nrOfObjects;
    }
}

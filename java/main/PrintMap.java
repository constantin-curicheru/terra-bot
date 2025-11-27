package main;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class PrintMap {
    private final ObjectMapper objectMapper = new ObjectMapper();
    public ArrayNode runCommand(Simulation simulation) {
        Map map = simulation.getMap();
        ArrayNode result = objectMapper.createArrayNode();
        for (int j = 0; j < map.getY_max(); j++) {
            for (int i = 0; i < map.getX_max(); i++) {
                ObjectNode squareNode = objectMapper.createObjectNode();
                Square square = map.get_square(i, j);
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
        if (square.getPlants() != null) nrOfObjects += square.getPlants().size();
        if (square.getAnimals() != null) nrOfObjects += square.getAnimals().size();
        return nrOfObjects;
    }
}

package main;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class PrintMap {
    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Iterates through the map and serializes each square's data.
     *
     * @param simulation The current simulation instance.
     * @return An ArrayNode containing the map details.
     */
    public ArrayNode runCommand(final Simulation simulation) {
        SimMap simMap = simulation.getSimMap();
        ArrayNode result = objectMapper.createArrayNode();

        for (int j = 0; j < simMap.getYMax(); j++) {
            for (int i = 0; i < simMap.getXMax(); i++) {
                ObjectNode squareNode = objectMapper.createObjectNode();
                Square square = simMap.getSquare(i, j);
                squareNode.putArray("section").add(i).add(j);
                squareNode.put("totalNrOfObjects", getNrObjects(square));
                squareNode.put("airQuality", square.getAir().getAirQuality());
                squareNode.put("soilQuality", square.getSoil().getSoilQuality());
                result.add(squareNode);
            }
        }
        return result;
    }

    private int getNrObjects(final Square square) {
        int nrOfObjects = 0;
        if (square.getWater() != null) {
            nrOfObjects++;
        }
        if (square.getPlant() != null) {
            nrOfObjects++;
        }
        if (square.getAnimal() != null) {
            nrOfObjects++;
        }
        return nrOfObjects;
    }
}

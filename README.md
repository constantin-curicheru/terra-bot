# TerraBot - Ecosystem Simulation and Robotic Interaction

This project implements a robust simulation engine for an autonomous ecosystem based on a two-dimensional grid. The system models complex interactions between biological entities (plants, animals) and environmental factors (air, soil, water), governed by physical rules and a central autonomous agent (TerraBot).

## Architecture and General Design

The system is built upon Object-Oriented Programming (OOP) principles, utilizing a strict hierarchical structure for entities and a sequential command execution model. The architecture separates the simulation state (`Simulation`, `SimMap`) from the command processing logic (`CommandRunner`).

### 1. Simulation Engine Life Cycle

The simulation does not run in real-time; instead, it is a discrete-event simulation driven by a list of timestamped commands. The synchronization logic is encapsulated within the `CommandRunner` class.

**The Catch-up Mechanism:**
Commands may arrive with temporal gaps (e.g., Command A at T=1, Command B at T=5). To ensure ecosystem continuity, the system simulates the missing time steps before executing the robot's action.

* **Logic:** In `CommandRunner.run()`, the difference between the `commandTimestamp` and the `currentTimestamp` is calculated.
* **Update Loop:** If the gap is greater than 1, the system iterates through every intermediate time unit. In each step, `simulation.updateSimulation()` is triggered, forcing plants to grow, animals to move, and environmental interactions to resolve, independent of the robot's actions.
* **Command Execution:** The specific robot command is executed only after the simulation state has been synchronized to the command's timestamp.

### 2. Map and Cell Management

The map (`SimMap`) consists of a grid of `Square` objects. The `Square` class acts as a complex container using composition, allowing multiple distinct entities to coexist at the same coordinate (x, y):
* One `Soil` instance.
* One `Air` instance.
* One `Water` instance.
* One `Plant` entity.
* One `Animal` entity.

**Passive Interactions (`Square.solveInteractions`):**
This method is executed at every time step to enforce environmental rules:
* **Air to Animal:** If `Air.isAirToxic()` returns true, the animal residing in that square transitions to the `SICK` state.
* **Water to Environment:** If water is present, it passively increases the air humidity via `Air.incHumidity` and soil water retention via `Soil.incWaterRetention` every two iterations.
* **Plant to Air:** Living plants contribute to air oxygenation through `Air.incOxygenLevel`, calculated based on the plant's type and maturity.

---

## Entity Hierarchies

The abstract class `Entity` defines common properties: `name`, `mass`, `type`, and the `isScanned` status.

### 1. Air Hierarchy
Subclasses of `Air` (e.g., `DesertAir`, `PolarAir`, `TropicalAir`) implement specific behaviors via the `changeWeatherImpact` method. This allows external commands to dynamically alter environmental parameters:
* **DesertAir:** Manages sandstorms which decrease air quality and visibility.
* **PolarAir:** Calculates quality based on ice crystal concentration and wind speed penalties.
* **TropicalAir:** Influenced by CO2 levels and rainfall bonuses.
* **MountainAir:** Calculates quality based on altitude and applies penalties for hiker presence.

### 2. Soil Hierarchy
Each soil type (`ForestSoil`, `SwampSoil`, etc.) implements the abstract method `soilBlock`. This returns a difficulty factor for robot movement:
* **SwampSoil:** Has a high blocking factor calculated via its `waterLogging` attribute.
* **DesertSoil:** Difficulty is influenced by salinity and water retention.

### 3. Plant Hierarchy
Plants manage a lifecycle state via the `Maturity` enum (`YOUNG`, `MATURE`, `OLD`, `DEAD`).
* **Growth:** The `grow()` method increments a growth level. When a threshold is reached, `updateMaturity()` advances the plant's stage.
* **Oxygen:** Total oxygen production (`calculateTotalOxygen`) is a sum of the species-specific base value and the maturity contribution.

### 4. Animal Hierarchy
Animals implement complex autonomous behaviors:
* **Movement:** In `moveAnimal`, movement logic enforces a speed limit. Animals only move on even time intervals relative to their last scan time (`scannedTimeDiff % 2`), effectively simulating a slower observation speed.
* **Feeding (`FeedingAnimals`):** The logic is modular. An animal attempts to feed on its current square first, then the target square.
    * **Accumulation:** The class uses `accumulateAnimalFecal` to store organic waste from multiple feeding actions during a single turn.
    * **Diet:** Carnivores/Parasites prioritize other animals, while Herbivores/Omnivores consume plants and water.
    * **Fertilization:** After feeding, animals deposit their accumulated fecal mass into the soil, increasing its organic matter.

---

## Robot Logic (TerraBot)

The `Robot` class centralizes agent state (energy, coordinates, inventory, database) and decision-making logic.

### 1. Navigation System (Greedy Best-First)
The `moveRobot` method implements a Greedy Best-First Search algorithm restricted to immediate neighbors:
* The robot generates `ComparingSquare` objects for valid adjacent cells (Up, Down, Left, Right).
* Each neighbor is evaluated using `Square.getScore()`, which aggregates risks:
    * Air toxicity.
    * Terrain difficulty (`soilBlock`).
    * Animal threat (`animalAttack`).
    * Vegetation density (`plantBlocking`).
* The robot moves to the cell with the minimum score and consumes energy equivalent to that score.

### 2. Sensor and Inventory System
The `ScanObject` command uses sensory attributes (`color`, `smell`, `sound`) provided in the input to identify the entity on the current square.
* If identification is successful, the entity is marked as scanned (`scan()`) and added to the robot's `inventory` (`Map<String, List<Entity>>`).
* This action consumes a fixed energy cost.

### 3. Terraforming (ImproveEnvironment)
The `ImproveEnvironment` command allows the robot to modify environmental parameters (e.g., `plantVegetation`, `fertilizeSoil`). Execution is gated by a strict dependency chain:
1.  **Inventory:** The robot must possess the specific entity required for the action.
2.  **Knowledge:** The robot must have "learned" the specific fact ("Method to...") via the `LearnFact` command, stored in its database.
3.  **Resources:** The robot must have sufficient energy.

---

## Design Patterns

1.  **Command Pattern:** Implemented via the `CommandRunner` class. This decouples the request (JSON input transformed into `CommandInput`) from the execution logic, delegating to specialized classes like `ScanObject`, `LearnFact`, or `PrintMap`.
2.  **Strategy Pattern (Implicit):** The calculation of quality scores and blocking factors varies based on the concrete entity type (`Air`, `Soil`), with each subclass implementing a different calculation strategy.
3.  **Composition:** The `Square` class uses composition to aggregate distinct entities at a single coordinate, allowing complex interactions without multiple inheritance.
4.  **Factory Method (Simplified):** The `Simulation` class uses factory-like methods (e.g., `getSpecificAir`, `getSpecificAnimal`) to instantiate specific entity types based on configuration strings.

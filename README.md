# Robot Localization in a Maze

This project implements a **probabilistic localization algorithm** for a robot navigating through a 2D maze. The robot uses sensor data and movement predictions to estimate its position within the maze using Bayesian filtering techniques.

## Overview

The program simulates a robot that:
- Starts at an unknown position in a maze
- Uses sensors to detect walls in four directions (North, East, South, West)
- Moves through the maze with some degree of uncertainty
- Continuously updates its probability distribution across all possible positions

This is an implementation of the **Markov Localization** (also known as Bayes filtering) algorithm, commonly used in robotics for position estimation.

## Project Structure

```
P2/
├── src/
│   ├── Main.java       # Entry point with maze setup and simulation
│   ├── Maze.java       # Core localization logic and probability calculations
│   ├── Node.java       # Represents a single position with probability data
│   └── ProbVar.java    # Constants for sensor and movement probabilities
└── bin/
    └── [compiled .class files]
```

## How It Works

### 1. **Initialization**
- The maze is represented as a 2D string array where `#####` represents walls and 5 spaces represent open areas
- Initially, the robot's position is unknown, so each empty square has an equal probability

### 2. **Filtering (Sensor Update)**
- The robot senses walls/spaces in all four directions
- Each position's probability is updated based on how well the sensor reading matches that location's actual surroundings
- Sensor accuracy probabilities:
  - Correctly sensing a wall: 90%
  - Correctly sensing a space: 95%
  - False positive (sensing wall when it's a space): 5%
  - False negative (sensing space when it's a wall): 10%

### 3. **Prediction (Movement Update)**
- After sensing, the robot moves in a specified direction
- Movement is imperfect with probabilities:
  - Move straight as intended: 75%
  - Drift left: 15%
  - Drift right: 10%
- The probability distribution is updated to reflect possible new positions

### 4. **Iteration**
- The filtering and prediction steps alternate, gradually converging on the robot's actual position
- After several sense-move cycles, the probability distribution typically shows a clear peak at the robot's true location

## How to Compile and Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Command line access (PowerShell, Command Prompt, or terminal)

### Compilation

Navigate to the project directory and compile all Java files:

```powershell
cd "current_directory"
javac -d bin src/*.java
```

### Running the Program

```powershell
java -cp bin Main
```

## Sample Output

The program outputs the probability distribution across the maze after each sensing and movement step:

```
Initial Maze:

[Initial probability distribution shown across all empty squares]

Maze after sensing (0, 1, 0, 0):

[Updated probabilities after first sensor reading]

Maze after moving E:

[Updated probabilities after moving East]

...
```

Each number represents the probability (as a percentage) that the robot is at that particular position.

## Simulation Sequence

The default simulation in `Main.java` follows this sequence:

1. **Sense**: (0, 1, 0, 0) - No wall West, wall North, no wall East, no wall South
2. **Move**: East
3. **Sense**: (0, 0, 0, 0) - No walls in any direction
4. **Move**: North
5. **Sense**: (1, 0, 0, 1) - Wall West, no wall North, no wall East, wall South
6. **Move**: North
7. **Sense**: (0, 0, 1, 0) - No wall West, no wall North, wall East, no wall South
8. **Move**: West
9. **Sense**: (0, 1, 0, 1) - No wall West, wall North, no wall East, wall South

## Key Classes

### `Maze.java`
- Manages the maze structure and all nodes
- Implements `filtering()` for sensor updates
- Implements `prediction()` for movement updates
- Normalizes probabilities to maintain a valid distribution

### `Node.java`
- Represents a single navigable position in the maze
- Stores wall information (which directions have walls)
- Calculates local probability based on sensor data
- Maintains both current and predicted probabilities

### `ProbVar.java`
- Contains all probability constants for sensors and movement
- Easy to modify for experimenting with different sensor/movement accuracies

## Customization

You can modify the simulation by:
- Changing the maze layout in `Main.java`
- Adjusting probability constants in `ProbVar.java`
- Creating different sensor/movement sequences
- Adding additional maze configurations

## Educational Context

This project demonstrates fundamental concepts in:
- **Artificial Intelligence**: Probabilistic reasoning under uncertainty
- **Robotics**: Localization and state estimation
- **Probability Theory**: Bayesian inference and conditional probability
- **Algorithms**: Recursive probability updates

## License

This is an academic project for educational purposes.

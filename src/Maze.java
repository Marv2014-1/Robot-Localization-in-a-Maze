import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;

/**
 * This class will accept a 2D string array representation of a maze.
 * ##### will represent a wall and 5 spaces will represent a space.
 * The constructor will then determine how many walls and spaces are present,
 * and be able to accept sensor data and movement directions. Each time this is done,
 * the probabilities of each space will be calculated through the use of a node class
 * which holds probability values and directional information. Finally, we are able to
 * print the maze 
 *
 */

public class Maze {

	private String[][] stringArr;
	private int emptySquares;
	private double initProb;

	private ArrayList<Node> list;

	/**
	 * Declare the nodes required to simulate each space in the maze. Since the
	 * initial location is unknown, each square will have an equal probability of
	 * having the robot.
	 * 
	 * @param mazeArr
	 */
	public Maze(String[][] mazeArr) {
		this.stringArr = mazeArr;
		list = new ArrayList<Node>();
		int obstacleCounter = 0;
		// loop through each space
		for (int i = 0; i < stringArr.length; i++) {
			for (int j = 0; j < stringArr[i].length; j++) {
				if (stringArr[i][j].equals("#####")) {
					obstacleCounter++;
				}
			}
		}
		// Calculate the number of empty squares to find initial probability
		int area = (mazeArr.length * mazeArr[0].length);
		emptySquares = area - obstacleCounter;
		initProb = 100 / (double) emptySquares;
		// Change the probability for each node
		for (int i = 0; i < stringArr.length; i++) {
			for (int j = 0; j < stringArr[i].length; j++) {
				if (!stringArr[i][j].equals("#####")) {
					// j is the horizontal length (x) and i is the vertical length(y)
					int north = 0, east = 0, south = 0, west = 0;

					if (stringArr[i - 1][j].equals("#####")) {
						north = 1;
					}
					if (stringArr[i][j + 1].equals("#####")) {
						east = 1;
					}
					if (stringArr[i + 1][j].equals("#####")) {
						south = 1;
					}
					if (stringArr[i][j - 1].equals("#####")) {
						west = 1;
					}
					Node tempNode = new Node(initProb / 100, north, east, south, west, i, j);
					list.add(tempNode);
				}
			}

		}
	}

	/**
	 * Simulate the sensor of the robot in the current environment. Each node will
	 * be updated with the current sensor data.
	 * 
	 * @param west  0/1 if there is a space/wall
	 * @param north 0/1 if there is a space/wall
	 * @param east  0/1 if there is a space/wall
	 * @param south 0/1 if there is a space/wall
	 */
	public void filtering(int west, int north, int east, int south) {
		// loop through each space
		for (int i = 0; i < stringArr.length; i++) {
			for (int j = 0; j < stringArr[i].length; j++) {
				if (!stringArr[i][j].equals("#####")) {
					int k = findNodeIndex(i, j);
					list.get(k).filterCalculations(west, north, east, south);
				}
			}

		}
		// Sum the probabilities and devise each node by the sum to smooth the
		// proportions.
		double sum = probSum();
		probProportions(sum);

	}

	/**
	 * Predict the probability changes after the given direction is taken
	 * 
	 * @param direction * 1 for north, 2 for east, 3 for south, and 4 for east
	 */
	public void prediction(int direction) {
		// loop through each space
		for (int i = 0; i < stringArr.length; i++) {
			for (int j = 0; j < stringArr[i].length; j++) {
				if (!stringArr[i][j].equals("#####")) {
					changeNodePrediction(i, j, direction);
				}
			}

		}
		setProbAsPrediction();
	}

	/**
	 * Finds a node in the maze and performs probability calculations based on the
	 * direction prediction.
	 * 
	 * @param x         position of the node
	 * @param y         position of the node
	 * @param direction 1 = north, 2 = east, 3 = south. 4 = east
	 */
	public void changeNodePrediction(int x, int y, int direction) {
		// the current node location
		int i = findNodeIndex(x, y);
		// the probability values of each direction
		double straightProb = 0;
		double leftProb = 0;
		double rightProb = 0;
		double behindProb = 0;
		double totalPredictionProb = 0;
		// Find the direction taken, and calculate the shifting probability
		// from the front, left, right, and behind.
		if (direction == 1) {
			if (list.get(i).getNorthWall() == 1) {
				straightProb = ProbVar.MOVE_STRAIGHT * list.get(i).getProb();
			}
			if (list.get(i).getWestWall() == 1) {
				leftProb = ProbVar.DRIFT_LEFT * list.get(i).getProb();
			} else {
				int k = findNodeIndex(x, y - 1);
				leftProb = list.get(k).getProb() * ProbVar.DRIFT_RIGHT;
			}
			if (list.get(i).getEastWall() == 1) {
				rightProb = ProbVar.DRIFT_RIGHT * list.get(i).getProb();
			} else {
				int k = findNodeIndex(x, y + 1);
				rightProb = list.get(k).getProb() * ProbVar.DRIFT_LEFT;
			}
			// If behind is empty and a value moves into the current node
			if (list.get(i).getSouthWall() == 0) {
				int k = findNodeIndex(x + 1, y);
				behindProb = ProbVar.MOVE_STRAIGHT * list.get(k).getProb();
			}
		} else if (direction == 2) {
			if (list.get(i).getEastWall() == 1) {
				straightProb = ProbVar.MOVE_STRAIGHT * list.get(i).getProb();
			}
			if (list.get(i).getNorthWall() == 1) {
				leftProb = ProbVar.DRIFT_LEFT * list.get(i).getProb();
			} else {
				int k = findNodeIndex(x - 1, y);
				leftProb = list.get(k).getProb() * ProbVar.DRIFT_RIGHT;
			}
			if (list.get(i).getSouthWall() == 1) {
				rightProb = ProbVar.DRIFT_RIGHT * list.get(i).getProb();
			} else {
				int k = findNodeIndex(x + 1, y);
				rightProb = list.get(k).getProb() * ProbVar.DRIFT_LEFT;
			}
			// If behind is empty and a value moves into the current node
			if (list.get(i).getWestWall() == 0) {
				int k = findNodeIndex(x, y - 1);
				behindProb = ProbVar.MOVE_STRAIGHT * list.get(k).getProb();
			}
		} else if (direction == 3) {
			if (list.get(i).getSouthWall() == 1) {
				straightProb = ProbVar.MOVE_STRAIGHT * list.get(i).getProb();
			}
			if (list.get(i).getEastWall() == 1) {
				leftProb = ProbVar.DRIFT_LEFT * list.get(i).getProb();
			} else {
				int k = findNodeIndex(x, y + 1);
				leftProb = list.get(k).getProb() * ProbVar.DRIFT_RIGHT;
			}
			if (list.get(i).getWestWall() == 1) {
				rightProb = ProbVar.DRIFT_RIGHT * list.get(i).getProb();
			} else {
				int k = findNodeIndex(x, y - 1);
				rightProb = list.get(k).getProb() * ProbVar.DRIFT_LEFT;
			}
			// If behind is empty and a value moves into the current node
			if (list.get(i).getNorthWall() == 0) {
				int k = findNodeIndex(x - 1, y);
				behindProb = ProbVar.MOVE_STRAIGHT * list.get(k).getProb();
			}
		} else if (direction == 4) {
			if (list.get(i).getWestWall() == 1) {
				straightProb = ProbVar.MOVE_STRAIGHT * list.get(i).getProb();
			}
			if (list.get(i).getSouthWall() == 1) {
				leftProb = ProbVar.DRIFT_LEFT * list.get(i).getProb();
			} else {
				int k = findNodeIndex(x + 1, y);
				leftProb = list.get(k).getProb() * ProbVar.DRIFT_RIGHT;
			}
			if (list.get(i).getNorthWall() == 1) {
				rightProb = ProbVar.DRIFT_RIGHT * list.get(i).getProb();
			} else {
				int k = findNodeIndex(x - 1, y);
				rightProb = list.get(k).getProb() * ProbVar.DRIFT_LEFT;
			}
			// If behind is empty and a value moves into the current node
			if (list.get(i).getEastWall() == 0) {
				int k = findNodeIndex(x, y + 1);
				behindProb = ProbVar.MOVE_STRAIGHT * list.get(k).getProb();
			}
		}
		// sum the probability from each direction
		totalPredictionProb = straightProb + leftProb + rightProb + behindProb;
		list.get(i).setPredictionProb(totalPredictionProb);
	}

	/**
	 * Sums up all of the probabilities in the list array
	 * 
	 * @return double of probability sums
	 */
	public double probSum() {
		double sum = 0;
		// loop through the entire array
		for (int i = 0; i < list.size(); i++) {
			sum += list.get(i).getProb();
		}
		return sum;
	}

	/**
	 * Once the prediction calculations are done, set them as the actual
	 * probability.
	 */
	public void setProbAsPrediction() {
		// loop through the entire array
		for (int i = 0; i < list.size(); i++) {
			list.get(i).setProb(list.get(i).getPredictionProb());
		}
	}

	/**
	 * devise the probability of each node by the sum of the whole to get an
	 * accurate proportion out of 100%
	 * 
	 * @param sum
	 */
	public void probProportions(double sum) {
		// loop through the entire array
		for (int i = 0; i < list.size(); i++) {
			double temp;
			temp = list.get(i).getProb() / sum;

			list.get(i).setProb(temp);
		}
	}

	/**
	 * returns the index of the node
	 * 
	 * @param x the y location of the node
	 * @param y the x location of the node
	 * @return
	 */
	public int findNodeIndex(int x, int y) {
		boolean found = false;
		int i = 0;
		// loop until the node is found
		while (i < list.size() && found != true) {
			if (list.get(i).getX() == x && list.get(i).getY() == y) {
				found = true;
			}
			i++;
		}
		i--;
		return i;
	}

	/**
	 * Prints the maze and performs some String manipulation to make it look nice.
	 * 
	 * @return
	 */
	public String printProbMaze() {
		String tempMaze = "";
		// Loop through the entire 2D String array
		for (int i = 0; i < stringArr.length; i++) {
			for (int j = 0; j < stringArr[i].length; j++) {
				if (!stringArr[i][j].equals("#####")) {
					Node tempNode = list.get(findNodeIndex(i, j));
					DecimalFormat formatter = new DecimalFormat("##.##");
					String formattedNumber = formatter.format(tempNode.getProb() * 100);
					if (formattedNumber.length() == 4) {
						String temp = "0" + formattedNumber;
						formattedNumber = temp;
					}
					if (formattedNumber.length() == 3) {
						String temp = "0" + formattedNumber + "0";
						formattedNumber = temp;
					}
					if (formattedNumber.length() == 2) {
						String temp = formattedNumber + ".00";
						formattedNumber = temp;
					}
					if (formattedNumber.length() == 1) {
						String temp = "0" + formattedNumber + ".00";
						formattedNumber = temp;
					}
					tempMaze += " " + formattedNumber + " ";
				} else {
					tempMaze += " ##### ";
				}
			}
			tempMaze += '\n';
		}
		return tempMaze;
	}

	/**
	 * Print a single node probability on the maze
	 * 
	 * @param x
	 * @param y
	 * @return
	 */
	public double printSquareProb(int x, int y) {
		Node node = list.get(findNodeIndex(x, y));
		return node.getProb();
	}

	/**
	 * return the number of empty squares
	 * 
	 * @return
	 */
	public int getEmptySquares() {
		return emptySquares;
	}

	public void setEmptySquares(int emptySquares) {
		this.emptySquares = emptySquares;
	}

}

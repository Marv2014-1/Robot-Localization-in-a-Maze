/**
 * This class creates a node that represents a probability location on the maze.
 * It is able to detect it's surrounding are and determine what spaces/walls are
 * around it. Once it receives sensor data, it is able to calculate it's current
 * probability by comparing the perceived data with the actual values.
 *
 */
public class Node {

	// Wall locations
	private int northWall;
	private int eastWall;
	private int southWall;
	private int westWall;
	// Probability values
	private double prob;
	private double predictionProb;
	private double northProb;
	private double eastProb;
	private double southProb;
	private double westProb;
	//The x and y location of this node compared to the map
	private int x;
	private int y;

	public Node(double initProb, int northWall, int eastWall, int southWall, int westWall, int x, int y) {
		this.prob = initProb;
		this.predictionProb = 0;
		this.northWall = northWall;
		this.eastWall = eastWall;
		this.southWall = southWall;
		this.westWall = westWall;
		this.x = x;
		this.y = y;
	}

	/**
	 * Determine which probabilities will be used on the current sensor data.
	 * 
	 * @param west  0/1 if there is a space/wall
	 * @param north 0/1 if there is a space/wall
	 * @param east  0/1 if there is a space/wall
	 * @param south 0/1 if there is a space/wall
	 */
	public void filterCalculations(int west, int north, int east, int south) {
		//Calculate the west probability
		if (west == 1 && westWall == 1) {
			westProb = ProbVar.WALL_AND_CORRECT;
		} else if (west == 1 && westWall == 0) {
			westProb = ProbVar.WALL_AND_NOT_CORRECT;
		} else if (west == 0 && westWall == 1) {
			westProb = ProbVar.SPACE_AND_NOT_CORRECT;
		} else if (west == 0 && westWall == 0) {
			westProb = ProbVar.SPACE_AND_CORRECT;
		}
		//Calculate the north probability
		if (north == 1 && northWall == 1) {
			northProb = ProbVar.WALL_AND_CORRECT;
		} else if (north == 1 && northWall == 0) {
			northProb = ProbVar.WALL_AND_NOT_CORRECT;
		} else if (north == 0 && northWall == 1) {
			northProb = ProbVar.SPACE_AND_NOT_CORRECT;
		} else if (north == 0 && northWall == 0) {
			northProb = ProbVar.SPACE_AND_CORRECT;
		}
		//Calculate the east probability
		if (east == 1 && eastWall == 1) {
			eastProb = ProbVar.WALL_AND_CORRECT;
		} else if (east == 1 && eastWall == 0) {
			eastProb = ProbVar.WALL_AND_NOT_CORRECT;
		} else if (east == 0 && eastWall == 1) {
			eastProb = ProbVar.SPACE_AND_NOT_CORRECT;
		} else if (east == 0 && eastWall == 0) {
			eastProb = ProbVar.SPACE_AND_CORRECT;
		}
		//Calculate the south probability
		if (south == 1 && southWall == 1) {
			southProb = ProbVar.WALL_AND_CORRECT;
		} else if (south == 1 && southWall == 0) {
			southProb = ProbVar.WALL_AND_NOT_CORRECT;
		} else if (south == 0 && southWall == 1) {
			southProb = ProbVar.SPACE_AND_NOT_CORRECT;
		} else if (south == 0 && southWall == 0) {
			southProb = ProbVar.SPACE_AND_CORRECT;
		}
		//Calculate the total probability
		this.prob = northProb * eastProb * southProb * westProb * prob;
	}

	public double getProb() {
		return prob;
	}

	public void setProb(double prob) {
		this.prob = prob;
	}

	public double getPredictionProb() {
		return predictionProb;
	}

	public void setPredictionProb(double predictionProb) {
		this.predictionProb = predictionProb;
	}

	public int getNorthWall() {
		return northWall;
	}

	public void setNorthWall(int northWall) {
		this.northWall = northWall;
	}

	public int getEastWall() {
		return eastWall;
	}

	public void setEastWall(int eastWall) {
		this.eastWall = eastWall;
	}

	public int getSouthWall() {
		return southWall;
	}

	public void setSouthWall(int southWall) {
		this.southWall = southWall;
	}

	public int getWestWall() {
		return westWall;
	}

	public void setWestWall(int westWall) {
		this.westWall = westWall;
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

}

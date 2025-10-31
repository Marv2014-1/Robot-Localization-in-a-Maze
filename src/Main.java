/**
 * This main class will create a 2D String array representing a maze. #####
 * means a wall and 5 spaces represent an empty area.
 * 
 * It will the print the following:
 * 
 * 1. Sensing: [0, 1, 0, 0] 
 * 2. Moving: E 
 * 3. Sensing: [0, 0, 0, 0] 
 * 4. Moving: N
 * 5. Sensing: [1, 0, 0, 1] 
 * 6. Moving: N 
 * 7. Sensing: [0, 0, 1, 0] 
 * 8. Moving: W
 * 9. Sensing: [0, 1, 0, 1
 *
 */
public class Main {

	public static void main(String[] args) {
		String[][] mazeArr = { { "#####", "#####", "#####", "#####", "#####", "#####", "#####", "#####", "#####" },
							   { "#####", "     ", "     ", "     ", "     ", "     ", "     ", "     ", "#####" },
							   { "#####", "     ", "#####", "     ", "#####", "     ", "#####", "     ", "#####" },
							   { "#####", "     ", "     ", "     ", "     ", "     ", "#####", "     ", "#####" },
							   { "#####", "     ", "     ", "     ", "#####", "     ", "     ", "     ", "#####" },
							   { "#####", "     ", "#####", "     ", "     ", "     ", "     ", "     ", "#####" },
							   { "#####", "     ", "#####", "     ", "#####", "     ", "#####", "     ", "#####" },
							   { "#####", "     ", "     ", "     ", "     ", "     ", "     ", "     ", "#####" },
							   { "#####", "#####", "#####", "#####", "#####", "#####", "#####", "#####", "#####", } };

		Maze maze = new Maze(mazeArr);

		System.out.println("Initial Maze:\n");
		System.out.println(maze.printProbMaze());

		maze.filtering(0, 1, 0, 0);
		System.out.println("Maze after sensing (0, 1, 0, 0):\n");
		System.out.println(maze.printProbMaze());

		maze.prediction(2);
		System.out.println("Maze after moving E:\n");
		System.out.println(maze.printProbMaze());

		maze.filtering(0, 0, 0, 0);
		System.out.println("Maze after sensing (0, 0, 0, 0):\n");
		System.out.println(maze.printProbMaze());

		maze.prediction(1);
		System.out.println("Maze after moving N:\n");
		System.out.println(maze.printProbMaze());

		maze.filtering(1, 0, 0, 1);
		System.out.println("Maze after sensing (1, 0, 0, 1):\n");
		System.out.println(maze.printProbMaze());

		maze.prediction(1);
		System.out.println("Maze after moving N:\n");
		System.out.println(maze.printProbMaze());

		maze.filtering(0, 0, 1, 0);
		System.out.println("Maze after sensing (0, 0, 1, 0):\n");
		System.out.println(maze.printProbMaze());

		maze.prediction(4);
		System.out.println("Maze after moving W:\n");
		System.out.println(maze.printProbMaze());

		maze.filtering(0, 1, 0, 1);
		System.out.println("Maze after sensing (0, 1, 0, 1):\n");
		System.out.println(maze.printProbMaze());

	}

}

import java.util.Scanner;
import java.util.Random;
import java.util.Arrays;
public class Portfolio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] grid = new char[5][10];
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 10; j++) {
                grid[i][j] = 'X';
            }
        }
        int[] robotPos = generateRandomPosition();
        int[] goalPos = generateRandomPosition();
        while (Arrays.equals(robotPos, goalPos)) {
            goalPos = generateRandomPosition();
        }
        grid[robotPos[0]][robotPos[1]] = 'O';
        grid[goalPos[0]][goalPos[1]] = 'G';
        System.out.println("See instructions? (Y/N)");
        char ans = sc.next().charAt(0);
        if (ans == 'Y') {
            printInstructions();
        }
        printGrid(grid);
        String funcResp = sc.next();
        int moves = 0;
        while (!funcResp.equals("!")) {
            moves++;
            switch (funcResp.charAt(0)) {
                case 'l' -> moveLeft(grid, funcResp.charAt(5) - '0', robotPos);
                case 'r' -> moveRight(grid, funcResp.charAt(6) - '0', robotPos);
                case 'u' -> moveUp(grid, funcResp.charAt(3) - '0', robotPos);
                case 'd' -> moveDown(grid, funcResp.charAt(5) - '0', robotPos);
                case 'm' -> moveRandom(grid, robotPos);
                default -> {
                    System.out.println("Invalid move.");
                }
            }
            if (didPlayerWin(grid)) {
                System.out.println("You won in " + moves + " moves! Resetting locations...");
                grid[robotPos[0]][robotPos[1]] = 'X';
                grid[goalPos[0]][goalPos[1]] = 'X';
                robotPos = generateRandomPosition();
                goalPos = generateRandomPosition();
                while (Arrays.equals(robotPos, goalPos)) {
                    goalPos = generateRandomPosition();
                }
                grid[robotPos[0]][robotPos[1]] = 'O';
                grid[goalPos[0]][goalPos[1]] = 'G';
                moves = 0;
            }
            printGrid(grid);
            funcResp = sc.next();
        }
    }
    public static void printInstructions() {
        String instructions = """
            This is a Java simulator to test basic pseudocode knowledge by moving a robot (represented as an O) across a 5x10 grid. 
            Your goal is to move the robot to the goalpoint (represented as a G). 
            After each valid move, a counter counting the amount of moves you have made will go up. 
            When you reach the goal, the simulator will display the number of moves you have made.
            You want to make the least amount of moves possible. 
            After each successful attempt, the starting location of the robot and goalpoint both reset. 
            The possible pseudocode moves are the following:
            -- left(n), where n is the number of times you move the robot left
            -- right(n), where n is the number of times you move the robot right
            -- up(n), where n is the number of times you move the robot up
            -- down(n), where n is the number of times you move the robot down
            -- moveRandom(), moves the robot to a random location on the grid

            Finally, to exit the simulator, simply type !
            """;
        System.out.println(instructions);
    }
    public static void printGrid(char[][] gridInput) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 10; j++) {
                System.out.print(gridInput[i][j]);
            }
            System.out.println();
        }
    }
    public static void moveLeft(char[][] gridInput, int n, int[] robotPos) {
        int i = robotPos[0], j = robotPos[1];
        if (checkValid(i, j - n)) {
            gridInput[i][j] = 'X';
            gridInput[i][j - n] = 'O';
            robotPos[0] = i; robotPos[1] = j - n;
        }
        else {
            System.out.println("Invalid move.");
        }
    }
    public static void moveRight(char[][] gridInput, int n, int[] robotPos) {
        int i = robotPos[0], j = robotPos[1];
        if (checkValid(i, j + n)) {
            gridInput[i][j] = 'X';
            gridInput[i][j + n] = 'O';
            robotPos[0] = i; robotPos[1] = j + n;
        }
        else {
            System.out.println("Invalid move.");
        }
    }
    public static void moveUp(char[][] gridInput, int n, int[] robotPos) {
        int i = robotPos[0], j = robotPos[1];
        System.out.println(n);
        if (checkValid(i - n, j)) {
            gridInput[i][j] = 'X';
            gridInput[i - n][j] = 'O';
            robotPos[0] = i - n; robotPos[1] = j;
        }
        else {
            System.out.println("Invalid move.");
        }
    }
    public static void moveDown(char[][] gridInput, int n, int[] robotPos) {
        int i = robotPos[0], j = robotPos[1];
        if (checkValid(i + n, j)) {
            gridInput[i][j] = 'X';
            gridInput[i + n][j] = 'O';
            robotPos[0] = i + n; robotPos[1] = j;
        }
        else {
            System.out.println("Invalid move.");
        }
    }
    public static void moveRandom(char[][] gridInput, int[] robotPos) {
        int i = robotPos[0], j = robotPos[1];
        int[] newPos = generateRandomPosition();
        gridInput[i][j] = 'X';
        gridInput[newPos[0]][newPos[1]] = 'O';
        robotPos[0] = newPos[0]; robotPos[1] = newPos[1];
    }
    public static boolean checkValid(int i, int j) {
        return ((0 <= i && i < 5) && (0 <= j && j < 10));
    }
    public static int[] generateRandomPosition() {
        Random rand = new Random();
        int i = rand.nextInt(5), j = rand.nextInt(10);
        int[] arr = {i, j};
        return arr;
    }
    public static boolean didPlayerWin(char[][] gridInput) {
        boolean goalFound = false;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 10; j++) {
                goalFound |= (gridInput[i][j] == 'G');
            }
        }
        return !goalFound;
    }
}

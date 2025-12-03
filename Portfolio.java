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
        grid[robotPos[0]][robotPos[1]] = 'X';
        grid[robotPos[0]][robotPos[1]] = 'G';
        System.out.println("See instructions? (Y/N)");
        char ans = sc.next().charAt(0);
        if (ans == 'Y') {
            printInstructions();
        }
        printGrid(grid);
        String funcResp = sc.next();
        while (!funcResp.equals("!")) {
            switch (funcResp.charAt(0)) {
                case 'l' -> moveLeft(grid, (int) funcResp.charAt(5), robotPos[0], robotPos[1]);
                case 'r' -> moveRight(grid, (int) funcResp.charAt(6), robotPos[0], robotPos[1]);
                case 'u' -> moveUp(grid, (int) funcResp.charAt(3), robotPos[0], robotPos[1]);
                case 'd' -> moveDown(grid, (int) funcResp.charAt(5), robotPos[0], robotPos[1]);
                case 'm' -> moveRandom(grid, robotPos[0], robotPos[1]);
                default -> System.out.println("Invalid move.");
            }
            if (didPlayerWin(grid)) {
                
            }
            else {

            }
            printGrid(grid);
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
    public static void moveLeft(char[][] gridInput, int n, int i, int j) {
        if (checkValid(i, j - n)) {
            gridInput[i][j] = 'X';
            gridInput[i][j - n] = 'O';
        }
        else {
            System.out.println("Invalid move.");
        }
    }
    public static void moveRight(char[][] gridInput, int n, int i, int j) {
        if (checkValid(i, j + n)) {
            gridInput[i][j] = 'X';
            gridInput[i][j + n] = 'O';
        }
        else {
            System.out.println("Invalid move.");
        }
    }
    public static void moveUp(char[][] gridInput, int n, int i, int j) {
        if (checkValid(i - n, j)) {
            gridInput[i][j] = 'X';
            gridInput[i - n][j] = 'O';
        }
        else {
            System.out.println("Invalid move.");
        }
    }
    public static void moveDown(char[][] gridInput, int n, int i, int j) {
        if (checkValid(i + n, j)) {
            gridInput[i][j] = 'X';
            gridInput[i + n][j] = 'O';
        }
        else {
            System.out.println("Invalid move.");
        }
    }
    public static void moveRandom(char[][] gridInput, int i, int j) {
        int[] newPos = generateRandomPosition();
        gridInput[i][j] = 'X';
        gridInput[newPos[0]][newPos[1]] = 'O';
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
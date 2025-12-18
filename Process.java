import controlP5.*;
import java.util.Random;
import java.util.Arrays;
ControlP5 cp5;
Textfield myTextfield;
char[][] grid;
int[] robotPos;
int[] goalPos;
int moves;
void setup() {
  size(1000, 600);
  background(255, 255, 100);
  grid = new char[5][10];
  for (int i = 0; i < 5; i++) {
    for (int j = 0; j < 10; j++) {
        grid[i][j] = 'X';
    }
  }
  robotPos = generateRandomPosition();
  goalPos = generateRandomPosition();
  while (Arrays.equals(robotPos, goalPos)) {
    goalPos = generateRandomPosition();
  }
  grid[robotPos[0]][robotPos[1]] = 'O';
  grid[goalPos[0]][goalPos[1]] = 'G';
  moves = 0;
  cp5 = new ControlP5(this);
  PFont font = createFont("arial",50);
  myTextfield = cp5.addTextfield("")
    .setPosition(0, 510)
    .setSize(620, 75)
    .setAutoClear(false)
    .setFont(font);
  cp5.addButton("submit1")
  .setPosition(640, 510)
  .setSize(160, 75)
  .setLabel("DOCS")
  .setFont(font);
  cp5.addButton("submit2")
  .setPosition(820, 510)
  .setSize(160, 75)
  .setLabel("Run")
  .setFont(font);
}
boolean isActive = false;
boolean invalidBox = false;
void draw() {
  background(255, 255, 100);
  drawGrid();
  drawInputBox();
  if (isActive) {
    drawInstructions();
  }
}
void drawGrid() {
  strokeWeight(6);
  for (int col = 0; col <= 1000; col += 100) {
     line(col, 0, col, 500);
  }
  for (int row = 0; row <= 500; row += 100) {
     line(0, row, 1000, row);
  }
}
void drawInputBox() {
  //textSize(64);
  //fill(0, 0, 0);
}
void drawInstructions() {
  String instructions = """
    This is a Java simulator to test basic pseudocode knowledge by moving a robot across the screen.
    Your goal is to move the robot to the goalpoint (the green box).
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
  fill(50, 0, 255);
  rect(0, 0, 1000, 500);
  fill(0, 255, 0);
  textSize(18);
  text(instructions, 0, 0);
}
void moveLeft(char[][] gridInput, int n, int[] robotPos) {
    int i = robotPos[0], j = robotPos[1];
    if (checkValid(i, j - n)) {
        gridInput[i][j] = 'X';
        gridInput[i][j - n] = 'O';
        robotPos[0] = i; robotPos[1] = j - n;
    }
    else {
        invalidBox = true;
    }
}
void moveRight(char[][] gridInput, int n, int[] robotPos) {
    int i = robotPos[0], j = robotPos[1];
    if (checkValid(i, j + n)) {
        gridInput[i][j] = 'X';
        gridInput[i][j + n] = 'O';
        robotPos[0] = i; robotPos[1] = j + n;
    }
    else {
        invalidBox = true;
    }
}
void moveUp(char[][] gridInput, int n, int[] robotPos) {
    int i = robotPos[0], j = robotPos[1];
    if (checkValid(i - n, j)) {
        gridInput[i][j] = 'X';
        gridInput[i - n][j] = 'O';
        robotPos[0] = i - n; robotPos[1] = j;
    }
    else {
        invalidBox = true;
    }
}
void moveDown(char[][] gridInput, int n, int[] robotPos) {
    int i = robotPos[0], j = robotPos[1];
    if (checkValid(i + n, j)) {
        gridInput[i][j] = 'X';
        gridInput[i + n][j] = 'O';
        robotPos[0] = i + n; robotPos[1] = j;
    }
    else {
        invalidBox = true;
    }
}
void moveRandom(char[][] gridInput, int[] robotPos) {
    int i = robotPos[0], j = robotPos[1];
    int[] newPos = generateRandomPosition();
    gridInput[i][j] = 'X';
    gridInput[newPos[0]][newPos[1]] = 'O';
    robotPos[0] = newPos[0]; robotPos[1] = newPos[1];
}
boolean checkValid(int i, int j) {
    return ((0 <= i && i < 5) && (0 <= j && j < 10));
}
int[] generateRandomPosition() {
    Random rand = new Random();
    int i = rand.nextInt(5), j = rand.nextInt(10);
    int[] arr = {i, j};
    return arr;
}
boolean didPlayerWin(char[][] gridInput) {
    boolean goalFound = false;
    for (int i = 0; i < 5; i++) {
        for (int j = 0; j < 10; j++) {
            goalFound |= (gridInput[i][j] == 'G');
        }
    }
    return !goalFound;
}
void submit1() {
  isActive = !isActive;
}
void submit2() {
  moves++;
  String funcResp = myTextfield.getText();
  switch (funcResp.charAt(0)) {
    case 'l': {
      moveLeft(grid, funcResp.charAt(5) - '0', robotPos);
      break;
    }
    case 'r': {
      moveRight(grid, funcResp.charAt(6) - '0', robotPos);
      break;
    }
    case 'u': {
      moveUp(grid, funcResp.charAt(3) - '0', robotPos);
      break;
    }
    case 'd': {
      moveDown(grid, funcResp.charAt(5) - '0', robotPos);
      break;
    }
    case 'm': {
      moveRandom(grid, robotPos);
      break;
    }
    default: {
       invalidBox = true;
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
  myTextfield.setText("");
}

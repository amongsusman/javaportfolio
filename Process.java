void setup() {
  size(1000, 600);
  background(255, 255, 100);
}
boolean isActive = false;
void draw() {
  drawGrid();
  drawInputBox();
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

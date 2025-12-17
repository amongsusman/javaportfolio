import controlP5.*;
ControlP5 cp5;
Textfield myTextfield;
void setup() {
  size(1000, 600);
  background(255, 255, 100);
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
void submit1() {
  
}
void submit2() {
  System.out.println(myTextfield.getText());
}

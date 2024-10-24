package environment;

import lifeform.LifeForm;

public class Environment {

  Cell[][] cells;
  int row1;
  int col1;

  Environment(int rows, int col) {
    cells = new Cell[rows][col];
    for (int i = 0; i < rows; i++) {
      for (int j = 0; j < col; j++) {
        cells[i][j] = new Cell();
      }
    }
    row1 = rows;
    col1 = col;
  }

  boolean addLifeForm(LifeForm lf, int row, int col) {
    if (row1 > row && col1 > col) {
      cells[row][col].addLifeForm(lf);
      return true;
    }
    return false;
  }

  void removeLifeForm(int row, int col) {
    if (row1 > row && col1 > col) {
      cells[row][col].removeLifeForm();
    }
  }

  LifeForm getLifeForm(int row, int col) {
    return cells[row][col].getLifeForm();

  }
}

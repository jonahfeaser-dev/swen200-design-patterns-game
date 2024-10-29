package environment;

import lifeform.LifeForm;
import weapon.Weapon;

public class Environment {

  private Cell[][] cells;
  private int row1;
  private int col1;
  private static Environment singleton;

  private Environment(int rows, int col) {
    this.row1 = rows;
    this.col1 = col;

    cells = new Cell[rows][col];
    for (int i = 0; i < rows; i++) {
      for (int j = 0; j < col; j++) {
        cells[i][j] = new Cell();
      }
    }
  }

  public static Environment getEnvironment(int rows, int col) {
    if (singleton == null) {
      singleton = new Environment(rows, col);
    }
    return singleton;
  }

  boolean addLifeForm(LifeForm lf, int row, int col) {
    if (row1 > row && col1 > col) {
      cells[row][col].addLifeForm(lf);
      lf.setLocation(row, col);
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
    if (row1 > row && col1 > col) {
      return cells[row][col].getLifeForm();
    }
    return null;
  }

  public static void resetSingleton() {
    singleton = null;
  }

  public int getNumRows() {
    return row1;
  }
  public int getNumCols() {
    return col1;
  }

  public boolean addWeapon(Weapon weapon, int row, int col) {
    if (row1 > row && col1 > col) {
      return cells[row][col].addWeapon(weapon);
    }
    return false;
  }

  public Weapon removeWeapon(Weapon weapon, int row, int col) {
    if (row1 > row && col1 > col) {
      return cells[row][col].removeWeapon(weapon);
    }
    return null;
  }

  public void clearBoard() {
    for (int i = 0; i < row1; i++) {
      for (int j = 0; j < col1; j++) {
        cells[i][j].removeLifeForm();
        cells[i][j].clearWeapons();
      }
    }
  }

  public Weapon[] getWeapons(int row, int col) {
    if (row1 > row && col1 > col) {
      return cells[row][col].getWeapons();
    }
    return null;
  }

  public double getDistance(int row1, int col1, int row2, int col2) {
    double distance;
    if (row1 == row2) {
      distance = Math.abs(col1 - col2) * 5;
    } else if (col1 == col2) {
      distance = Math.abs(row1 - row2) * 5;
    } else {
      distance = Math.sqrt(Math.pow(Math.abs(row1 - row2) * 5, 2)
              + Math.pow(Math.abs(col1 - col2) * 5, 2));
    }
    return distance;
  }

  public double getDistance(LifeForm lf1, LifeForm lf2) {
    return getDistance(lf1.getRow(), lf1.getCol(), lf2.getRow(), lf2.getCol());
  }



}

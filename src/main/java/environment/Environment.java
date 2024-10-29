package environment;

import exceptions.EnvironmentException;
import lifeform.LifeForm;
import weapon.Weapon;

public class Environment {

  private Cell[][] cells;
  private int lastRow;
  private int lastCol;
  private static Environment singleton;

  private Environment(int rows, int col) {
    lastRow = rows;
    lastCol = col;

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
    if (lastRow > row && lastCol > col) {
      cells[row][col].addLifeForm(lf);
      lf.setLocation(row, col);
      return true;
    }
    return false;
  }

  void removeLifeForm(int row, int col) {
    if (lastRow > row && lastCol > col) {
      cells[row][col].removeLifeForm();
    }
  }

  LifeForm getLifeForm(int row, int col) {
    if (lastRow > row && lastCol > col) {
      return cells[row][col].getLifeForm();
    }
    return null;
  }

  public static void resetSingleton() {
    singleton = null;
  }

  public int getNumRows() {
    return lastRow;
  }
  public int getNumCols() {
    return lastCol;
  }

  public boolean addWeapon(Weapon weapon, int row, int col) {
    if (lastRow > row && lastCol > col) {
      return cells[row][col].addWeapon(weapon);
    }
    return false;
  }

  public Weapon removeWeapon(Weapon weapon, int row, int col) {
    if (lastRow > row && lastCol > col) {
      return cells[row][col].removeWeapon(weapon);
    }
    return null;
  }

  public void clearBoard() {
    for (int i = 0; i < lastRow; i++) {
      for (int j = 0; j < lastCol; j++) {
        cells[i][j].removeLifeForm();
        cells[i][j].clearWeapons();
      }
    }
  }

  public Weapon[] getWeapons(int row, int col) {
    if (lastRow > row && lastCol > col) {
      return cells[row][col].getWeapons();
    }
    return null;
  }

  public double getDistance(int row1, int col1, int row2, int col2) throws EnvironmentException {
    if (row1 < 0 || row2 < 0 || row1 > lastRow || row2 > lastRow ) {
      throw new EnvironmentException("out of bounds");
    }
    if (col1 < 0 || col2 < 0 || col1 > lastCol || col2 > lastCol) {
      throw new EnvironmentException("out of bounds");
    }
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

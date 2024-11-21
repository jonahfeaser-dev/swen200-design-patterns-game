package gameboard;

import environment.Cell;
import environment.Environment;
import gameplay.EnvironmentObserver;
import gui.GUI;
import lifeform.LifeForm;
import weapon.Weapon;

import javax.swing.*;

import static gui.GUI.e;

public class GameBoard implements EnvironmentObserver {


  private Cell[][] board;
  private LifeForm lifeform;
  private static int row;
  private static int col;
  private int currentRow;
  private int currentCol;
  private Weapon weapon1;
  private Weapon weapon2;
  private static JButton[][] mapArray;
  private static Environment environment;
  private static GameBoard singleton;

  public GameBoard() {

  }
  private GameBoard(int rows, int cols, JButton[][] mapArray, Environment environment) {
    this.row = rows;
    this.col = cols;
    this.mapArray = mapArray;
    this.environment = environment;
    this.board = new Cell[12][12];
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {
        board[r][c] = new Cell();
      }
    }

  }


  public static GameBoard getGameBoard(int rows, int cols, JButton[][] mapArray, Environment environment) {
    if (singleton == null) {
      singleton = new GameBoard(row, col, mapArray, environment);
    }
    return singleton;
  }

  public static GameBoard getInstance() {
    if (singleton == null) {
      throw new IllegalStateException("Game board already initialized");
    }
    return singleton;
  }



  public void setCurrentCell(int rows, int cols) {
    if (isValidCell(rows, cols)) {
      currentRow = row;
      currentCol = col;
    } else {
      System.out.println("Invalid Cell");
    }
  }

  public boolean isValidCell(int currRow, int currCol) {
    return currRow >= 0 && currRow < row && currCol >= 0 && currCol < col;
  }

  public LifeForm getLifeform() {
    int focusRow = environment.focusRow;
    int focusCol = environment.focusCol;

    //if (isValidCell(focusRow, focusCol)) {
      //return environment.getLifeForm(focusRow, focusCol);
    //return board[focusRow][focusCol].getLifeForm();
    return Environment.getInstance().getLifeForm(focusRow, focusCol);
  }


  @Override
  public void updateCell(int row, int col, LifeForm lifeform, Weapon weapon1, Weapon weapon2) {
    if (row < 0 || row >= board.length || col < 0 || col >= board[0].length) {
      System.out.println("Invalid cell coordinates: (" + row + ", " + col + ")");
      return;
    }

    // Access the target cell
    Cell cell = board[row][col];

    // Update the LifeForm in the cell
    cell.addLifeForm(lifeform);

    // Update the weapons in the cell
    cell.addWeapon(weapon1);
    cell.addWeapon(weapon2);

    // Optionally log or print the changes for debugging
    System.out.println("Updated cell (" + row + ", " + col + ") with:");
    if (lifeform != null) {
      System.out.println("  LifeForm: " + lifeform.getName() + " (HP: " + lifeform.getCurrentLifePoints() + ")");
    } else {
      System.out.println("  LifeForm: None");
    }

    System.out.println("  Weapon 1: " + (weapon1 != null ? weapon1.toString() : "None"));
    System.out.println("  Weapon 2: " + (weapon2 != null ? weapon2.toString() : "None"));
  }

}

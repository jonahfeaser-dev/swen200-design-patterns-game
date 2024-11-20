package gameboard;

import environment.Cell;
import environment.Environment;
import gameplay.EnvironmentObserver;
import gui.GUI;
import lifeform.LifeForm;
import weapon.Weapon;

import javax.swing.*;

public class GameBoard implements EnvironmentObserver {


  private Cell[][] board;
  private LifeForm lifeform;
  private int row;
  private int col;
  private int currentRow;
  private int currentCol;
  private Weapon weapon1;
  private Weapon weapon2;
  private JButton[][] mapArray;
  private Environment environment;
  private GameBoard gb;

  public GameBoard() {

  }
  public GameBoard(int rows, int cols, JButton[][] mapArray, Environment environment) {
    this.row = rows;
    this.col = cols;
    this.mapArray = mapArray;
    this.environment = environment;

    this.board = new Cell[rows][cols];
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {
        board[r][c] = new Cell();
      }
    }

    /*
    Environment env = Environment.getEnvironment(10,10);
    env.addObserver(this);
     */
  }

  /*
  public GameBoard getGameBoard() {
    if (gb == null) {
      gb = new GameBoard(row, col, mapArray, environment);
    }
    return gb;
  }

   */

  public void setCurrentCell(int rows, int cols) {
    if (isValidCell(rows, cols)) {
      currentRow = row;
      currentCol = col;
    } else {
      System.out.println("Invalid Cell");
    }
  }

  public boolean isValidCell(int rows, int cols) {
    return rows >= 0 && rows < row && cols >= 0 && cols < col;
  }

  public LifeForm getLifeform() {
    if (isValidCell(currentRow, currentCol)) {
      return board[currentRow][currentCol].getLifeForm();
    }
    return null;
  }

  @Override
  public void updateCell(int row, int col, LifeForm lifeform, Weapon weapon1, Weapon weapon2) {


    /*
    this.row = row;
    this.col = col;
    this.lifeform = lifeform;
    this.weapon1 = weapon1;
    this.weapon2 = weapon2;

     */
  }

}

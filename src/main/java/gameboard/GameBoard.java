package gameboard;

import environment.Cell;
import environment.Environment;
import gameplay.EnvironmentObserver;
import lifeform.LifeForm;
import weapon.Weapon;

public class GameBoard implements EnvironmentObserver {

  private LifeForm lifeform;
  private int row;
  private int col;
  private Weapon weapon1;
  private Weapon weapon2;

  public GameBoard() {
    Environment env = Environment.getEnvironment(10,10);
    env.addObserver(this);
  }

  public LifeForm getLifeform() {
    return lifeform;
  }

  @Override
  public void updateCell(int row, int col, LifeForm lifeform, Weapon weapon1, Weapon weapon2) {
    this.row = row;
    this.col = col;
    this.lifeform = lifeform;
    this.weapon1 = weapon1;
    this.weapon2 = weapon2;
  }

}

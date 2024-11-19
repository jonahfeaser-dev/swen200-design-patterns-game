package command;

import environment.Environment;
import gameboard.GameBoard;
import lifeform.Human;

public class MoveCommand implements Command {

  GameBoard gameBoard;
  Environment game;
  Human bob = new Human("bob", 2, 2);
  private boolean executed = false;

  public void execute() {
    game.addLifeForm(bob, 0,0);
    game.moveLifeForm(bob);
    executed = true;
  }

  public boolean isExecuted() {
    return executed;
  }

  @Override
  public void reset() {

  }
}

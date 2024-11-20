package command;

import environment.Cell;
import environment.Environment;
import gameboard.GameBoard;
import lifeform.Human;
import lifeform.LifeForm;

public class MoveCommand implements Command {

  GameBoard gameBoard = new GameBoard();
  LifeForm thingInCell = gameBoard.getLifeform();
  private boolean executed = false;
  Environment environment = Environment.getEnvironment(0,0);

  public void execute() {
    environment.moveLifeForm(thingInCell);
    executed = true;
  }

  public boolean isExecuted() {
    return executed;
  }

  @Override
  public void reset() {

  }
}

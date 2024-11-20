package command;

import gameboard.GameBoard;
import lifeform.Human;
import lifeform.LifeForm;

public class TurnCommand implements Command {

  //Human bob = new Human("Bob", 10, 10);
  LifeForm lifeform = GameBoard.getInstance().getLifeform();
  boolean executed = false;

  int command;

  public TurnCommand(int button) {
    command = button;
  }

  public boolean isExecuted() {
    return executed;
  }

  Command TurnWestCommand = new Command() {

    public void execute() {
      lifeform.setDirection("West");
      executed = true;
    }

    public boolean isExecuted() {
      return executed;
    }

    @Override
    public void reset() {
      executed = false;
    }
  };

  Command TurnEastCommand = new Command() {
    public void execute() {
      bob.setDirection("East");
      executed = true;
    }

    public boolean isExecuted() {
      return executed;
    }

    @Override
    public void reset() {
      executed = false;
    }
  };

  Command TurnNorthCommand = new Command() {
    public void execute() {
      bob.setDirection("North");
      executed = true;
    }

    public boolean isExecuted() {
      return executed;
    }

    @Override
    public void reset() {
      executed = false;
    }
  };

  Command TurnSouthCommand = new Command() {
    public void execute() {
      bob.setDirection("South");
      executed = true;
    }

    public boolean isExecuted() {
      return executed;
    }

    @Override
    public void reset() {
      executed = false;
    }
  };

  public void execute() {
    switch (command) {
      case 0:
        TurnWestCommand.execute();
        System.out.println("Turn West");
        break;
      case 1:
        TurnEastCommand.execute();
        System.out.println("Turn East");
        break;
      case 2:
        TurnNorthCommand.execute();
        System.out.println("Turn North");
        break;
      case 3:
        TurnSouthCommand.execute();
        System.out.println("Turn South");
        break;
    }
  }

  @Override
  public void reset() {
    executed = false;
  }
}

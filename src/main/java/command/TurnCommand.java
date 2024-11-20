package command;

import environment.Environment;
import lifeform.Human;

public class TurnCommand implements Command {

  //Human bob = new Human("Bob", 10, 10);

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
      Environment env = Environment.getInstance();
      env.getLifeForm(env.focusRow, env.focusCol).setDirection("West");
      env.notifyObservers(env.focusRow,env.focusCol, env.getLifeForm(env.focusRow, env.focusCol), null, null);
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
      Environment env = Environment.getInstance();
      env.getLifeForm(env.focusRow, env.focusCol).setDirection("East");
      env.notifyObservers(env.focusRow,env.focusCol, env.getLifeForm(env.focusRow, env.focusCol), null, null);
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
      Environment env = Environment.getInstance();
      env.getLifeForm(env.focusRow, env.focusCol).setDirection("North");
      env.notifyObservers(env.focusRow,env.focusCol, env.getLifeForm(env.focusRow, env.focusCol), null, null);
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
      Environment env = Environment.getInstance();
      env.getLifeForm(env.focusRow, env.focusCol).setDirection("South");
      env.notifyObservers(env.focusRow,env.focusCol, env.getLifeForm(env.focusRow, env.focusCol), null, null);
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

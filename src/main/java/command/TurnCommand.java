package command;

import environment.Environment;
import gameboard.GameBoard;
import lifeform.Human;
import lifeform.LifeForm;

public class TurnCommand implements Command {

  Human bob = new Human("Bob", 10, 10);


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
      GameBoard gameBoard = GameBoard.getInstance();
      if(env.getLifeForm(env.focusRow, env.focusCol) != null) {
        //LifeForm focuslifeform = env.getLifeForm(env.focusRow, env.focusCol);
        LifeForm focuslifeform = gameBoard.getLifeform();
        focuslifeform.setDirection("West");
        env.notifyObservers(env.focusRow,env.focusCol, env.getLifeForm(env.focusRow, env.focusCol), focuslifeform.getWeapon(), focuslifeform.getWeapon2());
        executed = true;
      } else {
        System.out.println("No LifeForm to turn");
      }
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
      GameBoard gameBoard = GameBoard.getInstance();
      if(env.getLifeForm(env.focusRow, env.focusCol) != null) {
        //LifeForm focuslifeform = env.getLifeForm(env.focusRow, env.focusCol);
        LifeForm focuslifeform = gameBoard.getLifeform();
        focuslifeform.setDirection("East");
        env.notifyObservers(env.focusRow,env.focusCol, env.getLifeForm(env.focusRow, env.focusCol), focuslifeform.getWeapon(), focuslifeform.getWeapon2());
        executed = true;
      } else {
        System.out.println("No LifeForm to turn");
      }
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
      GameBoard gameBoard = GameBoard.getInstance();
      if(env.getLifeForm(env.focusRow, env.focusCol) != null) {
        //LifeForm focuslifeform = env.getLifeForm(env.focusRow, env.focusCol);
        LifeForm focuslifeform = gameBoard.getLifeform();
        focuslifeform.setDirection("North");
        env.notifyObservers(env.focusRow,env.focusCol, env.getLifeForm(env.focusRow, env.focusCol), focuslifeform.getWeapon(), focuslifeform.getWeapon2());
        executed = true;
      } else {
        System.out.println("No LifeForm to turn");
      }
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
        GameBoard gameBoard = GameBoard.getInstance();
        if(env.getLifeForm(env.focusRow, env.focusCol) != null) {
        //LifeForm focuslifeform = env.getLifeForm(env.focusRow, env.focusCol);
        LifeForm focuslifeform = gameBoard.getLifeform();
        focuslifeform.setDirection("South");
        env.notifyObservers(env.focusRow,env.focusCol, env.getLifeForm(env.focusRow, env.focusCol), focuslifeform.getWeapon(), focuslifeform.getWeapon2());
        executed = true;
      } else {
        System.out.println("No LifeForm to turn");
      }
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

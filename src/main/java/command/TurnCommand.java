package command;

import lifeform.Human;

public class TurnCommand implements Command {

  Human bob = new Human("Bob", 10, 10);
  String direction;

  int command;

  public TurnCommand(int button) {
    command = button;
  }

  Command TurnWestCommand = () -> {bob.setDirection("West");};
  Command TurnEastCommand = () -> {bob.setDirection("East");};
  Command TurnNorthCommand = () -> {bob.setDirection("North");};
  Command TurnSouthCommand = () -> {bob.setDirection("South");};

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
}

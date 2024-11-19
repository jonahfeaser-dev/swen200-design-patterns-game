package command;

import lifeform.Human;

public class TurnCommand implements Command {

  Human bob = new Human("Bob", 10, 10);
  String direction;
  public TurnCommand(String direction) {
    this.direction = direction;
  }

  public void execute() {}

  Command TurnWestCommand = () -> {bob.setDirection("West");};
  Command TurnEastCommand = () -> {bob.setDirection("East");};
  Command TurnNorthCommand = () -> {bob.setDirection("North");};
  Command TurnSouthCommand = () -> {bob.setDirection("South");};
}

package command;

import lifeform.Human;

public class AcquireWeaponCommand implements Command {

  Human bob = new Human("bob", 10, 10)  ;


  public void execute() {

  }

  @Override
  public boolean isExecuted() {
    return true;
  }

  @Override
  public void reset() {

  }
}

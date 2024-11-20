package command;

import environment.Environment;
import lifeform.LifeForm;
import weapon.Weapon;

public class DropWeaponCommand implements Command {

  private boolean executed = false;

  @Override
  public void execute() {
  Environment e = Environment.getInstance();
  LifeForm l = null;
  if(e.getLifeForm(e.focusRow, e.focusCol) != null) {
    l = e.getLifeForm(e.focusRow, e.focusCol);
  } else {
    System.out.println("No life form to drop weapon");
  }

  if(l != null && l.hasWeapon()) {
    Weapon weapon  = l.getWeapon();
    e.addWeapon(weapon, e.focusRow, e.focusCol);
    l.dropWeapon();
  } else {
    System.out.println("No weapon to drop");
  }
  System.out.println("Weapon dropped");
  executed = true;
  }

  @Override
  public boolean isExecuted() {
    return executed;
  }

  @Override
  public void reset() {
    executed = false;
  }
}

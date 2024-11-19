package command;

import lifeform.Human;
import lifeform.LifeForm;
import weapon.Weapon;

public class ReloadCommand implements Command {

  Human lifeform = new Human("Bob", 2, 3);

  public void execute() {
    if(lifeform.hasWeapon()) {
      Weapon weapon = lifeform.getWeapon();
      weapon.reload();
    }
    System.out.println("Weapon Reloaded");
  }
}

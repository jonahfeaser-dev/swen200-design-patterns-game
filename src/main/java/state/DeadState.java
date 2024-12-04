package state;

import environment.Environment;
import lifeform.LifeForm;
import weapon.Weapon;

import java.util.Random;

public class DeadState extends ActionState {
  Environment e = Environment.getInstance();
  public DeadState(AIContext context, LifeForm lifeform) {
    super(context, lifeform);
  }
  void respawn() {
    LifeForm life = lifeform;
    if(lifeform.hasWeapon()) {
      Weapon wep = lifeform.getWeapon();
      Random randomI = new Random();
      int randomRow = randomI.nextInt(1, 13);
      int randomCol = randomI.nextInt(1, 13);
      lifeform.dropWeapon();
      e.removeWeapon(wep, lifeform.getRow(), lifeform.getCol());
      e.addWeapon(wep, randomRow, randomCol);
    }
    e.removeLifeForm(lifeform.getRow(), lifeform.getCol());
    e.addLifeForm(life, life.getRow(),life.getCol());
    //lifeform.respawnHealth();
    //context.setCurrentState(context.getNoWeaponState());
  }
  @Override
  void executeAction() {
  if(lifeform.getCurrentLifePoints() == 0) {
    respawn();
    context.setCurrentState(context.getNoWeaponState());
    System.out.println("Respawning...");
  }
  }
}

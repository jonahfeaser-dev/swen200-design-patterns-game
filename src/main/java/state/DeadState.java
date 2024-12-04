package state;

import environment.Environment;
import lifeform.LifeForm;
import weapon.Weapon;

import java.util.Random;

public class DeadState extends ActionState {

  Environment environment = Environment.getInstance();

  public DeadState(AiContext context, LifeForm lifeform) {
    super(context, lifeform);
  }

  void respawn() {
    LifeForm life = lifeform;
    if (lifeform.hasWeapon()) {
      Weapon wep = lifeform.getWeapon();
      Random randomI = new Random();
      int randomRow = randomI.nextInt(1, 13);
      int randomCol = randomI.nextInt(1, 13);
      lifeform.dropWeapon();
      if (lifeform.getRow() < 0) {
        environment.removeWeapon(wep, 0, 0);
      } else {
        environment.removeWeapon(wep, lifeform.getRow(), lifeform.getCol());
      }
      environment.addWeapon(wep, randomRow, randomCol);
    }
    if (lifeform.getRow() < 0 || lifeform.getCol() < 0) {
      environment.removeLifeForm(lifeform.getRow() + 1, lifeform.getCol() + 1);
    } else {
      environment.removeLifeForm(lifeform.getRow(), lifeform.getCol());
    }
    if (lifeform.getRow() < 0) {
      environment.addLifeForm(life, 0,0);
    } else {
      environment.addLifeForm(life, life.getRow(),life.getCol());
    }
    lifeform.respawnHealth();
    context.setCurrentState(context.getNoWeaponState());
  }

  @Override
  void executeAction() {
    if (lifeform.getCurrentLifePoints() == 0) {
      respawn();
      context.updateTime(1);
      System.out.println("Respawning...");
    }
  }
}

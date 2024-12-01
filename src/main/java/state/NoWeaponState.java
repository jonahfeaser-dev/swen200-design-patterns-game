package state;

import environment.Environment;
import lifeform.LifeForm;
import weapon.Weapon;

import java.util.Random;

public class NoWeaponState extends ActionState {
  Environment e = context.getEnvironment();
  public NoWeaponState(AIContext context, LifeForm lifeform) {
    super(context, lifeform);
  }


  void attackTarget() {
    lifeform.getWeapon().fire(lifeform.getWeapon().getMaxRange());
    if(lifeform.getWeapon().getCurrentAmmo() <= 0) {
      context.setCurrentState(context.getOutOfAmmoState());
    }

  }

  void aquireWeapon() {

  }


  void respawn() {

  }


  void reload() {

  }
  void search() {
    Random random = new Random();
    String newDirection = lifeform.getDirection();
    while(newDirection.equals(lifeform.getDirection())) {
      int randomInt = random.nextInt(1, 5);
      switch (randomInt) {
        case 1:
          lifeform.setDirection("North");
          break;
        case 2:
          lifeform.setDirection("East");
          break;
        case 3:
          lifeform.setDirection("South");
          break;
        case 4:
          lifeform.setDirection("West");
          break;
      }
    }
    Random randomMove = new Random();
    int randomM = randomMove.nextInt(1,3);
    switch (randomM) {
      case 1: e.moveLifeForm(lifeform);
        break;
      case 2:
        break;
    }
    System.out.println("Lifeform searching");
  }


  @Override
  void executeAction() {
    if(lifeform.getCurrentLifePoints() <= 0) {
      context.setCurrentState(context.getDeadState());
    } else {
      Weapon[] weapons = e.getWeapons(lifeform.getRow(), lifeform.getCol());
      if(weapons != null && weapons.length > 0 && weapons[0] != null) {
        Weapon[] wep = e.getWeapons(lifeform.getRow(), lifeform.getCol());
        lifeform.pickUpWeapon(wep[0]);
        context.setCurrentState(context.getHasWeaponState());
      } else {
        search();
      }
    }
  }

}

package state;

import environment.Environment;
import gameboard.GameBoard;
import lifeform.Alien;
import lifeform.Human;
import lifeform.LifeForm;

import java.util.Random;

public class HasWeaponState extends ActionState {
  Environment e = Environment.getInstance();

  public HasWeaponState(AIContext context, LifeForm lifeform) {
    super(context, lifeform);
  }

  void attackTarget() {
    if (lifeform.getWeapon().getShotsLeft() > 0) {
      if (findTarget() != null) {
        if((findTarget() instanceof Human && lifeform instanceof Alien) || (findTarget() instanceof Alien
        && lifeform instanceof Human)) {
          lifeform.attack(findTarget(), lifeform.getWeapon().getMaxRange());
        }
      } else {
        search();
      }
    } else {
      context.setCurrentState(context.getOutOfAmmoState());
    }
  }

  public LifeForm findTarget() {

    if (lifeform == null) {
      System.out.println("No life form found at focus.");
      return null;
    }

    String direction = lifeform.getDirection();
    LifeForm target = null;
    double distance = 0;

    switch (direction) {
      case "North":
        for (int i = lifeform.getRow() - 1; i >= 0; i--) {// Move northward (decreasing rows)
          if (e.getLifeForm(i, lifeform.getCol()) != null) {
            target = e.getLifeForm(i, lifeform.getCol());
            distance = e.getDistance(lifeform, target);
            break; // Stop at the first target
          }
        }
        break;

      case "East":
        for (int i = lifeform.getCol() + 1; i < e.getNumCols(); i++) { // Move eastward (increasing cols)
          if (e.getLifeForm(lifeform.getRow(), i) != null) {
            target = e.getLifeForm(lifeform.getRow(), i);
            distance = e.getDistance(lifeform, target);
            break; // Stop at the first target
          }
        }
        break;

      case "South":
        for (int i = lifeform.getRow() + 1; i < e.getNumRows(); i++) { // Move southward (increasing rows)
          if (e.getLifeForm(i, lifeform.getCol()) != null) {
            target = e.getLifeForm(i, lifeform.getCol());
            distance = e.getDistance(lifeform, target);
            break; // Stop at the first target
          }
        }
        break;

      case "West":
        for (int i = lifeform.getCol() - 1; i >= 0; i--) { // Move westward (decreasing cols)
          if (e.getLifeForm(lifeform.getRow(), i) != null) {
            target = e.getLifeForm(lifeform.getRow(), i);
            distance = e.getDistance(lifeform, target);
            break; // Stop at the first target
          }
        }
        break;

      default:
        System.out.println("Invalid direction: " + direction);
        return null;
    }

    if (target == null) {
      System.out.println("No target found in the direction: " + direction);
      return null;
    } else {
      System.out.println("Found target: " + target);
    }
    return target;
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
  }
  @Override
  void executeAction() {
    if(lifeform.getCurrentLifePoints() <= 0) {
      context.setCurrentState(context.getDeadState());
    } else {
      attackTarget();
    }
    e.notifyObservers(lifeform.getRow(), lifeform.getCol(), lifeform, lifeform.getWeapon(), lifeform.getWeapon2());
  }

}

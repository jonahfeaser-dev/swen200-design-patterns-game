package command;

import environment.Environment;
import lifeform.LifeForm;

public class AttackCommand implements Command {


  public void execute() {
    /*
    Environment e = Environment.getInstance();
    LifeForm l = null;
    if(e.getLifeForm(e.focusRow, e.focusCol) != null) {
      l = e.getLifeForm(e.focusRow, e.focusCol);
    } else {
      System.out.println("No life form found");
    }
    if( l != null) {
      String direction = l.getDirection();
      double distance = 0;
      LifeForm target = null;
      switch(direction) {
        case "North":
          boolean happened = false;
          for(int i = e.focusRow; i < e.getNumRows(); i++) {
            if(e.getLifeForm(i, e.focusCol) != null && !happened) {
              distance = e.getDistance(e.getLifeForm(i, e.focusCol), l);
              target = e.getLifeForm(i, e.focusCol);
              happened = true;
            }
          }
          l.attack(target, (int) distance);
          break;
        case "East":
          boolean happened2 = false;
          for(int i = e.focusCol; i < e.getNumCols(); i++) {
            if(e.getLifeForm(e.focusRow, i) != null && !happened2) {
              distance = e.getDistance(e.getLifeForm(e.focusRow, i), l);
              target = e.getLifeForm(e.focusRow, i);
              happened2 = true;
            }
          }
          l.attack(target, (int) distance);
          break;

     */

    Environment e = Environment.getInstance();
    LifeForm attacker = e.getLifeForm(e.focusRow, e.focusCol);

    if (attacker == null) {
      System.out.println("No life form found at focus.");
      return;
    }

    String direction = attacker.getDirection();
    LifeForm target = null;
    double distance = 0;

    switch (direction) {
      case "North":
        for (int i = e.focusRow - 1; i >= 0; i--) { // Move northward (decreasing rows)
          if (e.getLifeForm(i, e.focusCol) != null) {
            target = e.getLifeForm(i, e.focusCol);
            distance = e.getDistance(attacker, target);
            break; // Stop at the first target
          }
        }
        break;

      case "East":
        for (int i = e.focusCol + 1; i < e.getNumCols(); i++) { // Move eastward (increasing cols)
          if (e.getLifeForm(e.focusRow, i) != null) {
            target = e.getLifeForm(e.focusRow, i);
            distance = e.getDistance(attacker, target);
            break; // Stop at the first target
          }
        }
        break;

      case "South":
        for (int i = e.focusRow + 1; i < e.getNumRows(); i++) { // Move southward (increasing rows)
          if (e.getLifeForm(i, e.focusCol) != null) {
            target = e.getLifeForm(i, e.focusCol);
            distance = e.getDistance(attacker, target);
            break; // Stop at the first target
          }
        }
        break;

      case "West":
        for (int i = e.focusCol - 1; i >= 0; i--) { // Move westward (decreasing cols)
          if (e.getLifeForm(e.focusRow, i) != null) {
            target = e.getLifeForm(e.focusRow, i);
            distance = e.getDistance(attacker, target);
            break; // Stop at the first target
          }
        }
        break;

      default:
        System.out.println("Invalid direction: " + direction);
        return;
    }

    if (target == null) {
      System.out.println("No target found in the direction: " + direction);
      return;
    }

    // Perform the attack
    attacker.attack(target, (int) distance);

    System.out.println("Attack executed: Target health now " + target.getCurrentLifePoints());

    }

  @Override
  public boolean isExecuted() {
    return false;
  }

  @Override
  public void reset() {

  }
}


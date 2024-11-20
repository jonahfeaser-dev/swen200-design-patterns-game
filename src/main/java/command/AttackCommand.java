package command;

import environment.Environment;
import lifeform.LifeForm;

public class AttackCommand implements Command {


  public void execute() {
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

      }
    }
  }

  public boolean isExecuted() {
    return true;
  }

  public void reset() {

  }
}

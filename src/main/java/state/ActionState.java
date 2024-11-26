package state;

import environment.Environment;
import lifeform.LifeForm;

public abstract class ActionState {

  protected AIContext context;
  protected Environment e;
  protected LifeForm lifeform;

  public ActionState(AIContext context, LifeForm lifeform) {
    this.context = context;
    this.lifeform = lifeform;

  }

  abstract void executeAction();

}

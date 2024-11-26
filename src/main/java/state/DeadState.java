package state;

import lifeform.LifeForm;

public class DeadState extends ActionState {

  public DeadState(AIContext context, LifeForm lifeform) {
    super(context, lifeform);
  }

  @Override
  void executeAction() {

  }
}

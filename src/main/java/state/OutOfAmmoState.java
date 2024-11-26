package state;

import lifeform.LifeForm;

public class OutOfAmmoState extends ActionState {

  public OutOfAmmoState(AIContext context, LifeForm lifeform) {
    super(context, lifeform);
  }

  @Override
  void executeAction() {

  }
}

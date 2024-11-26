package state;

import lifeform.LifeForm;

public class NoWeaponState extends ActionState {

  public NoWeaponState(AIContext context, LifeForm lifeform) {
    super(context, lifeform);
  }

  @Override
  void executeAction() {

  }
}

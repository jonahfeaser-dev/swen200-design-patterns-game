package command;

import exceptions.RecoveryRateException;
import lifeform.LifeForm;

public interface Command {

  public void execute();

  boolean isExecuted();
  
}

package command;

public class ConcreteCommand1 implements MockCommand {

  private boolean isExecuted;

  public void execute() {
    System.out.println("ConcreteCommand1 executed");
    isExecuted = true;
  }

  @Override
  public boolean isExecuted() {
    return isExecuted;
  }

  @Override
  public void reset() {
    isExecuted = false;
  }
}

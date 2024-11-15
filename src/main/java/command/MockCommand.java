package command;

public class MockCommand {

  private boolean executed = false;

  public void execute() {
    this.executed = true;
  }

  public boolean isExecuted() {
    return executed;
  }

  public void reset() {
    executed = false;
  }
}

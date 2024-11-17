package command;

public interface MockCommand {

  void execute();

  public boolean isExecuted();

  public void reset();
  /*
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

   */
}

package command;

public class Invoker {

  private MockCommand[] commands;


  public Invoker(){
    commands = new MockCommand[8]; //8 buttons on the remote
  }

  /**
   * Madison
   * @param button assigns command to a button
   * @param cmd the command being set
   */
  public void setCommand(int button, MockCommand cmd) {
    if (button >= 0 && button < commands.length) {
      commands[button] = cmd;
    } else {
      System.out.println("Invalid button"); // may need an exception
    }
  }

  /**
   * Madison
   * @param button that you want to press and executes the command
   *               associated with the button.
   */
  public void pressButton(int button) {
    if (button >= 0 && button < commands.length) {
      if (commands[button] != null) {
        commands[button].execute();
      } else {
        System.out.println("Invalid button");
      }
    } else {
      System.out.println("Invalid button index");
    }
  }

  /**
   * Madison
   * @param index of the button in the array
   * @return the Command.
   */
  public MockCommand getCommand(int index) {

    if (index >= 0 && index < 8) {
      return commands[index];
    }
    return null;
  }
}

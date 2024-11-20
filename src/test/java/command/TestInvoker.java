package command;

import org.junit.Test;

import static org.junit.Assert.*;

public class TestInvoker {



  /**
   * Assigns commands to buttons
   * Checks if they were assigned correctly
   */
  /*
  @Test
  public void testAssignCommands() {
    Invoker controller = new Invoker();
    Command cmd = new MoveCommand();
    Command cmd2 = new TurnCommand(0);

    controller.setCommand(0, cmd);
    controller.setCommand(1, cmd2);

    assertNotNull(controller.getCommand(0));
    assertNotNull(controller.getCommand(1));
  }

   */

  /**
   * Assigns commands to buttons
   * Press button 0 and verify command is executed
   * Press button 1 and verify command is executed
   */
  /*
  @Test
  public void testExecuteCommand() {
    Invoker controller = new Invoker();
    Command cmd = new TurnCommand(0);

    controller.setCommand(0, cmd);

    assertEquals(cmd, controller.getCommand(0));
    cmd.execute();
    assertTrue(cmd.isExecuted());

  }

   */

  /**
   * Assign commands to buttons
   * Reset state of mock commands
   * press both buttons and verify commands are executed
   */
  /*
  @Test
  public void testMultipleCommandExecution() {
    Invoker controller = new Invoker();
    Command cmd = new TurnCommand(1);
    Command cmd2 = new TurnCommand(2);

    controller.setCommand(1, cmd);
    controller.setCommand(2, cmd2);

    controller.pressButton(1);
    controller.pressButton(2);

    assertTrue(cmd.isExecuted());
    assertTrue(cmd2.isExecuted());

  }

   */


  /**
   * Assign command to button 0
   * Press invalid button at index 10;
   * ensure command for button 0 was not executed.
   */
  /*
  @Test
  public void testInvalidButton() {
    Invoker controller = new Invoker();
    Command cmd = new TurnCommand(0);

    controller.setCommand(0, cmd);
    controller.pressButton(10);

    assertFalse(cmd.isExecuted());
  }

   */

  /**
   * Don't assign a command to button 0
   * Presses button 0 and verifies no command is executed.
   */
  @Test
  public void testCommandNotAssigned() {
    Invoker controller = new Invoker();
    Command mockCommand1 = new MoveCommand();

    controller.pressButton(0);
    assertFalse(mockCommand1.isExecuted());
  }


}

package command;

import org.junit.Test;

import static org.junit.Assert.*;

public class TestInvoker {


  /**
   * Assigns commands to buttons
   * Checks if they were assigned correctly
   */
  @Test
  public void testAssignCommands() {
    Invoker controller = new Invoker();
    MockCommand mockCommand1 = new ConcreteCommand1();
    MockCommand mockCommand2 = new ConcreteCommand2();

    controller.setCommand(0, mockCommand1);
    controller.setCommand(1, mockCommand2);

    assertNotNull(controller.getCommand(0));
    assertNotNull(controller.getCommand(1));
  }

  /**
   * Assigns commands to buttons
   * Press button 0 and verify command is executed
   * Press button 1 and verify command is executed
   */
  @Test
  public void testExecuteCommand() {
    Invoker controller = new Invoker();
    MockCommand mockCommand1 = new ConcreteCommand1();
    MockCommand mockCommand2 = new ConcreteCommand2();

    controller.setCommand(0, mockCommand1);
    controller.setCommand(1, mockCommand2);

    controller.pressButton(0);
    assertTrue(mockCommand1.isExecuted());

    controller.pressButton(1);
    assertTrue(mockCommand2.isExecuted());
  }

  /**
   * Assign commands to buttons
   * Reset state of mock commands
   * press both buttons and verify commands are executed
   */
  @Test
  public void testMultipleCommandExecution() {
    Invoker controller = new Invoker();
    MockCommand mockCommand1 = new ConcreteCommand1();
    MockCommand mockCommand2 = new ConcreteCommand2();

    controller.setCommand(0, mockCommand1);
    controller.setCommand(1, mockCommand2);

    mockCommand1.reset();
    mockCommand2.reset();

    controller.pressButton(0);
    controller.pressButton(1);

    assertTrue(mockCommand1.isExecuted());
    assertTrue(mockCommand2.isExecuted());

  }

  /**
   * Assign command to button 0
   * Press invalid button at index 10;
   * ensure command for button 0 was not executed.
   */
  @Test
  public void testInvalidButton() {
    Invoker controller = new Invoker();
    MockCommand mockCommand1 = new ConcreteCommand1();

    controller.setCommand(0, mockCommand1);
    controller.pressButton(10);

    assertFalse(mockCommand1.isExecuted());
  }

  /**
   * Don't assign a command to button 0
   * Presses button 0 and verifies no command is executed.
   */
  @Test
  public void testCommandNotAssigned() {
    Invoker controller = new Invoker();
    MockCommand mockCommand1 = new ConcreteCommand1();

    controller.pressButton(0);
    assertFalse(mockCommand1.isExecuted());
  }
}

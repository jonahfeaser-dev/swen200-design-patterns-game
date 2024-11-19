package command;

import javax.swing.*;

public class InvokerBuilder extends JFrame{

  private Invoker controller;

  public InvokerBuilder(){
    controller = new Invoker();
  }

  public InvokerBuilder setButton(int button, MockCommand cmd){
    controller.setCommand(button, cmd);
    return this;
  }

  public Invoker build(){
    return controller;
  }

  /*
      button Index mapping
      0 - West
      1 - East
      2 - North
      3 - South
      4 - Move
      5 - Pick Up
      6 - Reload
      7 - Drop
      8 - Attack
   */
  public Invoker loadCommands() {
    this.setButton(6, new ConcreteCommand1());
    this.setButton(7, new ConcreteCommand2());
    return controller;
  }
}

/*
//frame with grid layout for buttons
setTitle("Controller");
setLayout(new GridLayout(3,3));

        //initialize commands for each button
        commands.add(new reloadCommand());
        commands.add(new turnNorthCommand());
        commands.add(new turnEastCommand());
        commands.add(new turnSouthCommand());
        commands.add(new turnWestCommand());
        commands.add(new moveCommand());
        commands.add(new attackCommand());
        commands.add(new dropCommand());
        commands.add(new acquireCommand());

 */
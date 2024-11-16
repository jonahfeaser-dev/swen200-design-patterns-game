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

  public Invoker loadCommands() {
    return null;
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
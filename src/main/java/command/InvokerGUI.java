package command;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class InvokerGUI {

  private Invoker controller;

  public InvokerGUI(Invoker controller) {
    this.controller = controller; // pass the build controller to the GUI
  }

  /*
  public void actionPerformed(ActionEvent e) {
    String commandName = e.getActionCommand();
    int buttonIndex = Integer.parseInt(commandName);
    controller.pressButton(buttonIndex);
  }

   */

  public void createControllerGUI(){
    JFrame frame = new JFrame("Controller");
    frame.setLayout(new GridLayout(4,2));

    ActionListener buttonListener = new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        String commandName = e.getActionCommand();
        int buttonIndex = Integer.parseInt(commandName);
        controller.pressButton(buttonIndex);
      }
    };

    for(int i = 0; i < 8; i++) {
      JButton button = new JButton("Button" + (i+1));
      button.setActionCommand(String.valueOf(i));
      button.addActionListener(buttonListener);
      frame.add(button);
    }

    frame.setSize(300,300);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setVisible(true);

  }

  public void startGUI() {
    SwingUtilities.invokeLater(new Runnable() {
      public void run() {
        createControllerGUI();
      }
    });
  }
}

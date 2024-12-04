package gameplay;

import environment.Environment;
import exceptions.RecoveryRateException;
import gui.Gui;
import lifeform.Alien;
import lifeform.Human;
import lifeform.LifeForm;
import state.AIContext;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Simulator implements TimerObserver {

  private SimpleTimer timer;
  private Environment environment;
  private List<AIContext> aiContexts;
  private Random rand = new Random();
  private int randomInt = rand.nextInt(10);

  public Simulator(Environment e, SimpleTimer timer, int numHumans, int numAliens) throws RecoveryRateException {
    environment = e;
    this.timer = timer;
    aiContexts = new ArrayList<AIContext>();

    for(int i = 0; i < numHumans; i++) {
      Human h = new Human("human", 30, randomInt);
      AIContext aiContext = new AIContext(h,environment);
      aiContexts.add(aiContext);
    }
    for(int i = 0; i < numAliens; i++) {
      Alien a = new Alien("alien", 30);
      AIContext aiContext = new AIContext(a,environment);
      aiContexts.add(aiContext);
    }
  }

  public void startSimulation() {
    timer.start();
  }

  @Override
  public void updateTime(int time) {
    for(AIContext aiContext : aiContexts) {
      aiContext.updateTime(time);
    }
    
  }

  public static void main(String[] args) {
    try {
      Gui gui = new Gui();
      Environment e = Environment.getEnvironment(12,12);
      SimpleTimer timer = new SimpleTimer(1000);
      Simulator simulator = new Simulator(e, timer, 4, 4);
      timer.addTimeObserver(simulator);
      simulator.startSimulation();

    } catch (RecoveryRateException e) {
      throw new RuntimeException(e);
    }

  }
}

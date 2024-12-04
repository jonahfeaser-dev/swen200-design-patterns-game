package gameplay;
import environment.Environment;
import exceptions.RecoveryRateException;
import gameboard.GameBoard;
import gui.Gui;
import lifeform.Alien;
import lifeform.Human;
import lifeform.LifeForm;
import recovery.RecoveryFractional;
import recovery.RecoveryLinear;
import state.AIContext;
import weapon.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Simulator implements TimerObserver {
  private Environment environment = Environment.getInstance();
  private List<AIContext> aiContexts;
  private Random random;
  private SimpleTimer timer;

  public Simulator(Environment environment, SimpleTimer timer, int numHumans, int numAliens) throws RecoveryRateException {
    this.environment = environment;
    this.aiContexts = new ArrayList<>();
    this.random = new Random();
    this.timer = timer;
    // Populate Environment with Humans
    for (int i = 0; i < 15; i++) {
      Human human = createRandomHuman();
      AIContext aiContext = new AIContext(human, environment);
      placeLifeFormRandomly(human);
      aiContexts.add(aiContext);
    }

    // Populate Environment with Aliens
    for (int i = 0; i < 10; i++) {
      Alien alien = createRandomAlien();
      AIContext aiContext = new AIContext(alien, environment);
      placeLifeFormRandomly(alien);
      aiContexts.add(aiContext);
    }


    // Add Weapons to the Environment
    addRandomWeapons(numHumans + numAliens);
  }

  /**
   * Creates a Human with a random amount of armor.
   */
  private Human createRandomHuman() {
    int armor = random.nextInt(10); // Random armor between 0 and 9
    return new Human("Human", 30, armor);
  }

  /**
   * Creates an Alien with a random recovery behavior and rate.
   */
  private Alien createRandomAlien() throws RecoveryRateException {
    double recoveryRate = random.nextDouble(); // Random recovery rate between 0.0 and 1.0
    if (random.nextBoolean()) {
      return new Alien("Alien", 30, new RecoveryFractional(recoveryRate), random.nextInt(5) + 1);
    } else {
      return new Alien("Alien", 30, new RecoveryLinear((int) (recoveryRate * 10)), random.nextInt(5) + 1);
    }
  }

  /**
   * Places a LifeForm randomly in the Environment.
   */
  private void placeLifeFormRandomly(LifeForm lifeform) {
    boolean placed = false;
    while (!placed) {
      int row = random.nextInt(environment.getNumRows());
      int col = random.nextInt(environment.getNumCols());
      placed = environment.addLifeForm(lifeform, row, col);
      System.out.println("Placed " + lifeform + " at: " + row + ", " + col);
    }
  }

  /**
   * Adds a weapon for each LifeForm in the Environment.
   */
  private void addRandomWeapons(int numWeapons) {
    for (int i = 0; i < numWeapons; i++) {
      Weapon weapon = createRandomWeapon();
      boolean placed = false;
      while (!placed) {
        int row = random.nextInt(environment.getNumCols());
        int col = random.nextInt(environment.getNumCols());
        placed = environment.addWeapon(weapon, row, col);
      }
    }
  }

  /**
   * Creates a random weapon, possibly with attachments.
   */
  private Weapon createRandomWeapon() {
    Weapon weapon;
    int weaponType = random.nextInt(3); // Randomly choose weapon type
    if (weaponType == 0) {
      weapon = new Pistol();
    } else if (weaponType == 1) {
      weapon = new PlasmaCannon();
    } else {
      weapon = new ChainGun();
    }

    // Randomly add up to 2 attachments
    for (int i = 0; i < 2; i++) {
      int attachmentType = random.nextInt(4); // Randomly choose attachment type
      if (attachmentType == 0) {
        weapon = new Scope(weapon);
      } else if (attachmentType == 1) {
        weapon = new Stabilizer(weapon);
      } else if (attachmentType == 2) {
        weapon = new PowerBooster(weapon);
      } else {
        break; // No more attachments
      }
    }
    return weapon;
  }

  /**
   * Starts the simulation.
   */
  public void startSimulation(SimpleTimer timer) {
    timer.addTimeObserver(this);
    timer.start();
  }

  @Override
  public void updateTime(int time) {
    // Update all AIContexts for each time step
    for (AIContext aiContext : aiContexts) {
      aiContext.updateTime(time);
    }
  }
}
/*
import environment.Environment;
import exceptions.RecoveryRateException;
import gameboard.GameBoard;
import gui.Gui;
import lifeform.Alien;
import lifeform.Human;
import lifeform.LifeForm;
import state.AIContext;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static gui.Gui.e;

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
    for (int i = 0; i < numHumans; i++) {
      Human h = new Human("human", 30, randomInt);
      AIContext aiContext = new AIContext(h, environment);
      System.out.println("Human made");
      aiContexts.add(aiContext);
    }
    for (int i = 0; i < numAliens; i++) {
      Alien a = new Alien("alien", 30);
      AIContext aiContext = new AIContext(a, environment);
      aiContexts.add(aiContext);
    }
  }

  public void startSimulation() {
    timer.start();
  }

  @Override
  public void updateTime(int time) {
    for (AIContext aiContext : aiContexts) {
      aiContext.updateTime(time);
      environment.notifyObservers(aiContext.getLifeForm().getRow(), aiContext.getLifeForm().getCol(), aiContext.getLifeForm(),
              aiContext.getLifeForm().getWeapon(), aiContext.getLifeForm().getWeapon2());
    }
  }
*/
/*
  public static void main(String[] args) {

    try {
      Gui gui = new Gui();
      gui.initializeEnvironment();
      Environment e = Environment.getEnvironment(12,12);
      SimpleTimer timer = new SimpleTimer(1000);
      Simulator simulator = new Simulator(e, timer, 15, 10);
      timer.addTimeObserver(simulator);
      e.addObserver(gui);
      simulator.startSimulation();

    } catch (RecoveryRateException e) {
      throw new RuntimeException(e);
    }


  }

 */




/*
    try {
      Gui gui = new Gui();
      e.addObserver(gui);
//simulator starts here for AI vs AI play
      SimpleTimer timer = new SimpleTimer(1000);
//15 humans
//10 Aliens
      Simulator sim = new Simulator(e, timer, 15, 10);
//start the timer
      timer.start();
    } catch (RecoveryRateException e) {
      e.printStackTrace();
    }
  }
}

 */

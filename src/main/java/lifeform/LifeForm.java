package lifeform;

import weapon.Weapon;

public abstract class LifeForm {
  private String myName;
  protected int currentLifePoints;
  int attackStrength;
  Weapon primaryWeapon;
  protected int row = -1;
  protected int col = -1;

  /**
   * Create an instance
   *
   * @param name   the name
   * @param points the life points
   */
  public LifeForm(String name, int points) {
    this(name, points, 5);
  }

  /**
   * @param name
   * @param points
   * @param attack
   */
  public LifeForm(String name, int points, int attack) {
    myName = name;
    currentLifePoints = points;
    attackStrength = attack;
  }

  /**
   * @return the name
   */
  public String getName() {
    return myName;
  }

  /**
   * @return amount of life points
   */
  public int getCurrentLifePoints() {
    return currentLifePoints;
  }

  /**
   * @param damage
   */
  void takeHit(int damage) {
    if (currentLifePoints - damage > 0) {
      currentLifePoints -= damage;
    } else {
      currentLifePoints = 0;
    }
  }

  /**
   * @return
   */
  public int getAttackStrength() {
    if (currentLifePoints <= 0) {
      return 0;
    }
    return attackStrength;
  }

  /**
   *
   * @param form
   * @param distance
   *
   */
  public void attack(LifeForm form, int distance) {
    if (hasWeapon() && primaryWeapon.getShotsLeft() > 0) {
      alreadyZeroHealth();
      form.takeHit(primaryWeapon.fire(distance));
    } else if (hasWeapon() && primaryWeapon.getShotsLeft() == 0) {
      if (distance <= 5) {
        alreadyZeroHealth();
        form.takeHit(this.getAttackStrength());
      }
    } else if (!hasWeapon()) {
      if (distance <= 5) {
        alreadyZeroHealth();
        form.takeHit(this.getAttackStrength());
      }
    }
  }

  /**
   *
   * @param w
   * @return
   *
   */
  public boolean pickUpWeapon(Weapon w) {
    if (!hasWeapon()) {
      primaryWeapon = w;
      return true;
    }
    return false;
  }

  /**
   *
   * @return
   */
  public Weapon dropWeapon() {
    if (hasWeapon()) {
      Weapon droppedWeapon = primaryWeapon; // Store the weapon being dropped
      primaryWeapon = null; // Clear the current weapon
      return droppedWeapon; // Return the dropped weapon
    }
    return null; // Return null if there was no weapon to drop
  }

  /**
   *
   * @return
   */
  public boolean hasWeapon() {
    if (primaryWeapon != null) {
      return true;
    } else {
      return false;
    }
  }

  /**
   *
   */
  public void alreadyZeroHealth() {
    if (currentLifePoints <= 0) {
      currentLifePoints = 0;
    }
  }

  public void setLocation(int row, int col) {
    if (row < 0 || col < 0) {
      return;
    }
    this.row = row;
    this.col = col;
  }

  public int getRow() {
    return row;
  }

  public int getCol() {
    return col;
  }


}


package environment;

import lifeform.LifeForm;

public class Cell {
  LifeForm entity;

  /**
   * @param lf the lifeform
   * @return true if lifeform added
   */

  public boolean addLifeForm(LifeForm lf) {
    if (entity == null) {
      entity = lf;
      return true;
    }
    System.out.println("Can not add Life Form");
    return false;
  }


  void removeLifeForm() {
    if (entity != null) {
      entity = null;
      System.out.println("Life Form was removed");
    }
  }

  /**
   * @return lifeform
   */
  public LifeForm getLifeForm() {
    if (entity == null) {
      return null;
    }
    return entity;
  }

}

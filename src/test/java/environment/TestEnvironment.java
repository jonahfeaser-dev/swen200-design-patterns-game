package environment;

import lifeform.LifeForm;
import lifeform.MockLifeForm;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

public class TestEnvironment {
  @Test
  public void testCellExists() {
    Environment c1 = new Environment(1, 1);
    assertNull(c1.getLifeForm(0, 0));
  }

  @Test
  public void testCellAddLifeForm() {
    Environment c2 = new Environment(2, 3);
    LifeForm bob = new MockLifeForm("Bob", 30);
    c2.addLifeForm(bob, 1, 2);
    assertEquals(bob, c2.getLifeForm(1, 2));
  }

  @Test
  public void testCellAddLifeForm2() {
    Environment c3 = new Environment(2, 3);
    LifeForm bob = new MockLifeForm("Bob", 30);
    c3.addLifeForm(bob, 0, 0);
    assertEquals(bob, c3.getLifeForm(0, 0));

    Environment c4 = new Environment(15, 16);
    LifeForm terry = new MockLifeForm("Terry", 30);
    c4.addLifeForm(terry, 14, 15);
    assertEquals(terry, c4.getLifeForm(14, 15));
  }

  @Test
  public void testCellRemoveLifeForm() {
    Environment c2 = new Environment(2, 3);
    LifeForm bob = new MockLifeForm("Bob", 30);
    c2.addLifeForm(bob, 1, 2);
    assertEquals(bob, c2.getLifeForm(1, 2));
    c2.removeLifeForm(1, 2);
    assertNull(c2.getLifeForm(1, 2));
  }
}

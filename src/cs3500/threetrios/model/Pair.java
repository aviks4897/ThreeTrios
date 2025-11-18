package cs3500.threetrios.model;

/**
 * This class is used to represent a pair of values.
 */
public class Pair {
  private final int first;
  private final int second;

  /**
   * This is the constructor for the pair class.
   */
  public Pair(int first, int second) {
    this.first = first;
    this.second = second;
  }

  /**
   * This is the getter method for the first private field.
   */
  public int getFirst() {
    return first;
  }

  /**
   * This is the getter method for the second private field.
   */
  public int getSecond() {
    return second;
  }

}


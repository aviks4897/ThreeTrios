package cs3500.threetrios.model;

/**
 * This is the Coord class that has
 * a row, a column, and a handIndex.
 */
public class Coord {

  private final int row;
  private final int col;
  private final int handIdx;

  /**
   * This is the constructor for the Coord class.
   */
  public Coord(int row, int col, int handIdx) {
    this.row = row;
    this.col = col;
    this.handIdx = handIdx;
  }

  public int getRow() {
    return row;
  }

  public int getCol() {
    return col;
  }

  public int getHandIdx() {
    return handIdx;
  }

}

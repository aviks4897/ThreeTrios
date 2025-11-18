package cs3500.threetrios.model;

/**
 * This class is used to represent the values that will go in the grid.
 * The Grid consists of a two-d array that is represented by the Cell enum class.
 * Each coordinate of the grid contains a Cell class that shows what type of
 * cell it is, Filled, Unfilled, or Hole. Additionally, the GridCells
 * contains the card associated with the cell, when it is placed.
 */
public class GridCells {
  private Cells cell;
  private SimpleCard card;

  /**
   * This is the constructor that will initialize cell to the
   * passed in state and card to null.
   */
  public GridCells(Cells cell) {
    this.cell = cell;
    this.card = null;
  }

  public GridCells(Cells cell, SimpleCard card) {
    this.cell = cell;
    this.card = card;
  }

  /**
   * This is the getter method for the cell private field.
   */
  public Cells getCell() {
    return cell;
  }

  /**
   * This is the setter method for the cell private field.
   */
  public void setCell(Cells cell) {
    if (this.cell == null || !this.cell.equals(Cells.Block)) {
      this.cell = cell;
    } else {
      throw new IllegalStateException();
    }
  }

  /**
   * This is the getter method for the card private field.
   */
  public SimpleCard getCard() {
    return card;
  }

  /**
   * This is the setter method for the card private field.
   */
  public void setCard(SimpleCard card) {
    if (!this.cell.equals(Cells.Block)) {
      this.card = card;
    } else {
      throw new IllegalStateException();
    }
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) {
      return true;
    }


    if (obj == null || getClass() != obj.getClass()) {
      return false;
    }


    GridCells other = (GridCells) obj;
    return card.equals(other.card) && cell == other.cell;
  }

  @Override
  public int hashCode() {
    return 0;
  }

  public GridCells copyOfGridCell() {
    return new GridCells(this.cell, this.card);
  }


}

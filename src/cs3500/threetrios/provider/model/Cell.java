package cs3500.threetrios.provider.model;

import cs3500.threetrios.provider.model.Card;

/**
 * Represents a cell in the grid for the ThreeTrios game. A cell can hold a card, be empty,
 * or be a "hole cell", which a player cannot play to. A player can play to an empty,
 * playable, cell.
 */
public interface Cell {

  /**
   * Creates a string representation of the cell, with a B or R for a card, a _ for an empty cell,
   * and a ' ' for a hole cell.
   * @return the string representation of the cell.
   */
  String toString();

  /**
   * Determines whether this cell has a card in it.
   * @return whether there is a card in this cell.
   */
  boolean isEmpty();

  /**
   * Determines whether this cell is a card cell.
   * @return whether this cell is a card cell.
   */
  boolean isCardCell();

  /**
   * Assigns the given card to be in this cell. Requires the cell to be playable and empty.
   * @param cardToPlay the card to assign to this cell.
   */
  void assignCard(Card cardToPlay);

  /**
   * Return the cell's card, if applicable.
   * @return the cell's card, or null.
   */
  Card card();
}

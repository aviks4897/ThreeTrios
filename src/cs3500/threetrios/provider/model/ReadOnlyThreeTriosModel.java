package cs3500.threetrios.provider.model;

import java.util.List;

import cs3500.threetrios.provider.model.Card;
import cs3500.threetrios.provider.model.PlayerColor;

/**
 * A ThreeTriosModel that can only be observed and not mutated. Can observe the current state
 * of the game as well as properties of the game and game board.
 */
public interface ReadOnlyThreeTriosModel {
  /**
   * Returns the grid list of this model. Modifying the returned list has no effect on the model.
   * @return the grid of this model.
   */
  List<Cell> grid();

  /**
   * Returns the number of cells in the game board.
   * @return total number of cells.
   */
  int gridSize();

  /**
   * Returns the possible cards list of this model. Modifying the returned list has no effect
   * on the model.
   * @return the possible cards.
   */
  List<Card> cards();

  /**
   * Returns the current player.
   * @return current player.
   */
  Player currPlayer();

  /**
   * Returns number of rows in grid.
   * @return number of rows.
   */
  int numRows();

  /**
   * Returns number of columns in grid.
   * @return number of columns.
   */
  int numCols();

  /**
   * Returns the contents of a cell at the given coordinates.
   * @param row 0-based row number of the grid.
   * @param col 0-based column number of the grid.
   * @return the card contents of the cell, or null if the cell is empty.
   * @throws IllegalArgumentException if row index or column index is negative or larger than the
   *         dimensions of the grid.
   */
  Card cellContents(int row, int col);

  /**
   * Returns the contents of a player's hand given the player's color.
   * Modifying the returned list of cards has no effect on the player.
   * @param color The color of the player.
   * @return The cards that the player is currently holding.
   */
  List<Card> playerHand(PlayerColor color);

  /**
   * Calculates the player's current score in the game. The score is determined by the total
   * number of cards in the player's hand added to the number of cards the player owns on the
   * board.
   * @param color the color of the player.
   * @return the score of the player.
   */
  int playerScore(PlayerColor color);

  /**
   * Determines which player (red or blue) owns the card in the cell at the given coordinate.
   * @param row the 0-based row number of the grid.
   * @param col the 0-based column number
   * @return the color of the card at the cell.
   * @throws IllegalArgumentException if row index or column index is negative or larger than the
   *         dimensions of the grid.
   * @throws IllegalStateException if the cell is empty or unplayable.
   */
  PlayerColor playerOwner(int row, int col);

  /**
   * Determines if the current player can play to the cell at the given coordinate.
   * @param row the 0-based row number of the grid.
   * @param col the 0-based column number
   * @return whether the cell can be played to.
   * @throws IllegalArgumentException if row index or column index is negative or larger than the
   *         dimensions of the grid.
   */
  boolean canPlay(int row, int col);

  /**
   * Determines how many cards will be flipped if the current player plays to the given
   * coordinate using the card at the given card index.
   * @param cardIdx 0-based index for the player's hand.
   * @param row 0-based row number for the grid.
   * @param col 0-based card number for the grid.
   * @return how many cards will be flipped during battle.
   * @throws IllegalArgumentException if row index or column index is negative or larger than the
   *         dimensions of the grid, or if card index is negative or greater than the number
   *         of cards in the current player's hand.
   * @throws IllegalStateException if the cell cannot be played to.
   */
  int battleCount(int cardIdx, int row, int col);

  /**
   * Determines whether the game has been completed, when all card cells have been filled.
   * @return a boolean representing whether the game is over.
   */
  boolean isGameOver();

  /**
   * Determines the winner of the game once it is over. The player with the most owned cards wins.
   * @return the player that wins the game.
   */
  Player winner();
}

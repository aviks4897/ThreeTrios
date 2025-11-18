package cs3500.threetrios.model;

import java.util.List;

/**
 * This is the ReadOnlyTTGModel which is responsible
 * for holding all the immutable methods needed for the game.
 */
public interface ReadOnlyTTGModel<C extends Card> extends ModelFeatures {
  /**
   * Returns a boolean value based on if the game is not over.
   *
   * @return the boolean value associated with the game being over.
   * @throws IllegalStateException if game has not started.
   */
  boolean isGameOver();

  /**
   * Returns the row length of the grid.
   *
   * @return the row length in the grid.
   */
  int getGridRowLength();

  /**
   * Returns the column length of the grid.
   *
   * @return the length of the column in the grid.
   */
  int getGridColumnLength();

  /**
   * Returns a grid cell from the grid.
   *
   * @return a grid cell.
   */
  GridCells getGridCell(int row, int col);

  /**
   * Returns a copy of the hand by player in the game. This means modifying the returned list
   * or the cards in the list has no effect on the game.
   *
   * @return a new list containing the cards in the player's hand in the same order
   *     as in the current state of the game.
   * @throws IllegalStateException if the game has not started
   */
  List<C> getHandByPlayerTurn();

  /**
   * Returns a copy of the hand when sent a player. This means modifying the returned list
   * or the cards in the list has no effect on the game.
   *
   * @return a new list containing the cards in the player's hand in the same order
   *     as in the current state of the game.
   * @throws IllegalStateException if the game has not started
   */
  List<C> getHand(PlayerColor playerColor);

  /**
   * Returns which player won the game.
   *
   * @return the player that won the game
   * @throws IllegalStateException if game has not started or game is not over.
   */
  PlayerColor gameWinner();

  /**
   * Returns the player whose turn it is in the current state of the game.
   *
   * @return the player whose turn it is.
   * @throws IllegalStateException if game has not started or game is not over.
   */
  PlayerColor getTurn();

  int getPlayerScore(PlayerColor playerColor);

  GridCells[][] getCopyOfGrid();

  void refreshView();
}

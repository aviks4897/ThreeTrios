package cs3500.threetrios.provider.model;

import java.util.List;

import cs3500.threetrios.controller.ThreeTriosGameFeatures;
import cs3500.threetrios.model.Card;

/**
 * The model interface for the ThreeTrios game. Allows for the creation of model variants that
 * all contain the basic rules of the game, with some variation.
 */
public interface ThreeTriosModel extends ReadOnlyThreeTriosModel {
  /**
   * Initializes the game with the given configuration files.
   * @param numRows the number of rows in the game board.
   * @param numCols the number of columns in the game board.
   * @param grid the grid of holes and card cells.
   * @param cards the cards for game play.
   * @throws IllegalStateException if the game has already started or is over.
   * @throws IllegalArgumentException if boardPath or cardPath are null, or if either of the
   *         files can't be found.
   * @throws IllegalStateException if any of the cards have duplicate names.
   */
  void initializeGame(int numRows, int numCols, List<Cell> grid, List<Card> cards);

  /**
   * Deals the correct amount of cards to each player at the start of the game, and assigns the
   * cards to the player's hands. Alternates the cards given in the card configuration file
   * between players.
   * @throws IllegalStateException if there are not enough cards to deal to players.
   */
  void dealCards();

  /**
   * Changes the turn from the player who just played to the other player.
   */
  void changePlayer();

  /**
   * Plays a card to the grid. Does nothing if the cell being played to already has a card
   * in it, or is not playable.
   * @param cardIdx 0-based index of the card to play in the current player's hand.
   * @param row 0-based index of the row to play to in the model's grid.
   * @param col 0-based index of the column to play to.
   * @throws IllegalArgumentException if the cardIdx or cellIdx is negative or greater than the
   *         number of cards or cells.
   */
  void playCard(int cardIdx, int row, int col);

  /**
   * Begins gameplay.
   */
  void startGame();

  /**
   * Sets the given ThreeTriosGameFeatures as a broadcaster for this model.
   * @param broadcaster the broadcaster to set.
   */
  void setBroadcaster(ThreeTriosGameFeatures broadcaster);
}

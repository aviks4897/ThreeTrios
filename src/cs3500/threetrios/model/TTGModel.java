package cs3500.threetrios.model;


import java.io.FileNotFoundException;

/**
 * Behaviors for the ThreeTriosGame.
 * The game consists of three structures:
 * <ul>
 *   <li>A deck of cards.</li>
 *   <li>A grid for the players to play cards to.</li>
 *   <li>Two players and their respective hands.</li>
 * </ul>
 * The goal of the game is to have the most cards that belong
 * to that respective player on the board
 * when all the card cells are filled on the board.
 *
 * @param <C> the type of cards used
 */
public interface TTGModel<C extends Card> extends ReadOnlyTTGModel<C> {
  /**
   * Starts the ThreeTriosGame. The deck from the configuration
   * file is used to setup the hands for the individual players.
   *
   * @throws IllegalStateException    if the game has not started or if the game is over.
   * @throws IllegalArgumentException if the deck is null.
   * @throws IllegalArgumentException if the deck has too few cards in it.
   * @throws IllegalArgumentException if there are an even number of cells in the grid.
   */
  void startGame() throws FileNotFoundException;

  /**
   * Allows for the player to place a card to an Unfilled card cell.
   *
   * @throws IllegalStateException    if the game has not started or the game is over.
   * @throws IllegalArgumentException if player tries to play card to a Filled or Blocked cell.
   * @throws IllegalArgumentException if player tries to play to an invalid
   *                                  row and column combination.
   */
  void placeCard(int row, int col, int handIdx) throws FileNotFoundException;


}

package cs3500.threetrios.provider.view;

import cs3500.threetrios.provider.player.ThreeTriosPlayerActions;

/**
 * Displays the current board for a game of ThreeTrios. Displays the current gamestate,
 * and shows cards that have been played, hole cells are represented as gray, and playable
 * cells are represented as white.
 */
public interface ThreeTriosBoard {

  /**
   * Adds the given ThreeTriosPlayerActions as a listener/subscriber to this board.
   * @param playerListener the listener to be added.
   */
  void addPlayerListener(ThreeTriosPlayerActions playerListener);

  /**
   * Ends gameplay to the board.
   */
  void gameEnd();
}

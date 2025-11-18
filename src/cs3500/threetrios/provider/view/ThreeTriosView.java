package cs3500.threetrios.provider.view;

import cs3500.threetrios.provider.player.ThreeTriosPlayerActions;

/**
 * GUI view of ThreeTrios game. Displays current board and each player's current hand.
 */
public interface ThreeTriosView {

  /**
   * Refreshes view to reflect changes in current game.
   */
  void refresh();

  /**
   * Displays the current game with the current board, and each player's hand.
   */
  void makeVisible();

  /**
   * Adds the given ThreeTriosPlayerActions as a listener/subscriber to this view.
   * @param playerListener the listener to add.
   */
  void setPlayerListener(ThreeTriosPlayerActions playerListener);

  /**
   * Displays the given message on the view for players to see.
   * @param message the message to be displayed.
   */
  void showMessage(String message);

  /**
   * Ends the game so cards and cells cannot be clicked.
   */
  void gameEnd();

  /**
   * Unhighlights a card if it was selected, but is not currently selected.
   */
  void unhighlight();
}

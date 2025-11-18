package cs3500.threetrios.provider.view;

import cs3500.threetrios.provider.player.ThreeTriosPlayerActions;

/**
 * Displays the hands of the two players in a game of ThreeTrios.
 */
public interface ThreeTriosHand {

  /**
   * Toggles the highlight depending on which player hand and which card is currently
   * being highlighted.
   * @param clickedRow the row number of the card that was clicked on.
   */
  void toggleHighlight(int clickedRow);

  /**
   * Unhighlights a card if it was selected, but is not currently selected.
   */
  void unhighlight();

  /**
   * Refreshes view of each hand to reflect changes in the model.
   */
  void refresh();

  /**
   * Adds the given ThreeTriosPlayerActions as a listener/subscriber to this hand.
   * @param playerListener the listener to be added.
   */
  void addPlayerListener(ThreeTriosPlayerActions playerListener);

  /**
   * Ends gameplay to the hand.
   */
  void gameEnd();

}

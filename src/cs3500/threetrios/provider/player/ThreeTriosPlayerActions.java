package cs3500.threetrios.provider.player;

import cs3500.threetrios.provider.controller.ThreeTriosGameFeatures;
import cs3500.threetrios.provider.model.PlayerColor;

/**
 * Represents a features interface for players to make moves in the ThreeTriosGame. Handles
 * communication between player moves in the view and the controller.
 */
public interface ThreeTriosPlayerActions {

  /**
   * Stores the card that was selected through the view.
   * @param cardIndex the index of the card in hand of the card selected.
   */
  void selectCard(int cardIndex);

  /**
   * Attempts to play the currently selected card to the given coordinates, selected in the view.
   * @param row the row to play the card to.
   * @param col the column to play the card to.
   */
  void selectCell(int row, int col);

  /**
   * Adds the given ThreeTriosGameFeatures as a listener/subscriber to this player actions.
   * @param listener the listener to add.
   */
  void addListener(ThreeTriosGameFeatures listener);

  /**
   * Notify the player to begin their turn.
   */
  void beginTurn();

  /**
   * Sets this player's color to be the correct model player's color.
   * @param color the color to set to.
   */
  void setColor(PlayerColor color);

  /**
   * Returns the color associated with this player.
   * @return the PlayerColor.
   */
  PlayerColor color();

  /**
   * Determines whether this player's view can be interacted with.
   * @return whether the view can be clicked on.
   */
  boolean canClick();

  /**
   * Returns whether it is this player's turn.
   * @return whether it is this player's turn.
   */
  boolean currentTurn();
}

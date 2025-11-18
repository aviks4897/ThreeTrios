package cs3500.threetrios.provider.controller;

import cs3500.threetrios.model.PlayerColor;

/**
 * Represents game features that manage gameplay and communication between game components.
 */
public interface ThreeTriosGameFeatures {
  /**
   * Instructs the model to play the move with the given information, or displays error messages
   * to the view.
   * @param cardIdx the index of the card in hand to be played by the player.
   * @param row the row to play the card.
   * @param col the column to play the card.
   * @return whether the card was successfully played.
   */
  boolean playCard(int cardIdx, int row, int col);

  /**
   * Notifies the player that it is their turn.
   * @param color the color of the current player's turn.
   */
  void notifyTurnChange(PlayerColor color);

  /**
   * Ends the game with the given player as the winner.
   * @param color the winner of the game.
   */
  void notifyGameEnd(PlayerColor color);

  /**
   * Displays the given message on the view for players to see.
   * @param message the message to be displayed.
   */
  void showMessage(String message);
}

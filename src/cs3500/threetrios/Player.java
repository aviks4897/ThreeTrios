package cs3500.threetrios;

import cs3500.threetrios.model.PlayerColor;
import cs3500.threetrios.model.PlayerType;

/**
 * This interface represents the Player interface in the
 * Three Trios game.
 */
public interface Player {

  /**
   * This method retrieves the type of the player,
   * whether they are machine or player.
   */
  PlayerType getPlayerType();

  /**
   * This method retrieves the color of the player,
   * whether they are red or blue.
   */
  PlayerColor getPlayerColor();

}

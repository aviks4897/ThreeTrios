package cs3500.threetrios;

import cs3500.threetrios.model.PlayerColor;
import cs3500.threetrios.model.PlayerType;
import cs3500.threetrios.model.SimpleCard;
import cs3500.threetrios.model.Strategy;
import cs3500.threetrios.model.TTGModel;

/**
 * This class represents the Human Player in the
 * three trios game.
 */
public class HumanPlayer implements Player {
  private final PlayerType playerType = PlayerType.Human;
  private final PlayerColor playerColor;

  /**
   * This represents the constructor in the human player class.
   */
  public HumanPlayer(TTGModel<SimpleCard> model, PlayerColor playerColor, Strategy strategy) {
    this.playerColor = playerColor;
    Strategy strategy1 = null;
  }

  @Override
  public PlayerType getPlayerType() {
    return playerType;
  }

  @Override
  public PlayerColor getPlayerColor() {
    return playerColor;
  }



}

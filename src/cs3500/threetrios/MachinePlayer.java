package cs3500.threetrios;

import cs3500.threetrios.model.PlayerColor;
import cs3500.threetrios.model.PlayerType;
import cs3500.threetrios.model.SimpleCard;
import cs3500.threetrios.model.Strategy;
import cs3500.threetrios.model.TTGModel;

/**
 * MachinePlayer class that implements
 * Player and specifies its type and strategy.
 */
public class MachinePlayer implements Player {
  private final PlayerType playerType = PlayerType.Machine;
  private final PlayerColor playerColor;
  private final Strategy strategy;

  /**
   * MachinePlayer constructor that takes in the model and PlayerColor
   * and the specific strategy.
   *
   * @param model       is the model of the game.
   * @param playerColor is the specific player color.
   * @param strategy    is the strategy passed in.
   */
  public MachinePlayer(TTGModel<SimpleCard> model, PlayerColor playerColor, Strategy strategy) {
    this.playerColor = playerColor;
    this.strategy = strategy;
  }

  @Override
  public PlayerType getPlayerType() {
    return playerType;
  }

  @Override
  public PlayerColor getPlayerColor() {
    return playerColor;
  }

  /**
   * This is the getter method for the strategy private field.
   */
  public Strategy getStrategy() {
    return strategy;
  }
}

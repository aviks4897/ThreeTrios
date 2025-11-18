package cs3500.threetrios.model;

/**
 * This is the Strategy Interface and it
 * determines the behavior of the strategies to
 * be used by the Players in the game.
 */
public interface Strategy {
  /**
   * This method takes in a model and a player
   * and returns the coordinate associated with
   * the best move.
   */
  Coord chooseMove(TTGModel<SimpleCard> model, PlayerColor forWhom);
}

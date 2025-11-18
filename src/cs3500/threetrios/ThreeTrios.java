package cs3500.threetrios;

import cs3500.threetrios.controller.TTGController;
import cs3500.threetrios.model.CornerStrategy;
import cs3500.threetrios.model.MaxFlippedStrategy;
import cs3500.threetrios.model.PlayerColor;
import cs3500.threetrios.model.SimpleCard;
import cs3500.threetrios.model.SoloTTGModel;
import cs3500.threetrios.model.TTGModel;
import cs3500.threetrios.view.ThreeTriosGUI;

import java.io.FileNotFoundException;

/**
 * Main class for constructing the GUI implementation.
 */

public final class ThreeTrios {

  /**
   * Main method to run the GUI.
   */
  public static void main(String[] args) throws FileNotFoundException {
    String firstPlayer = "human";
    String secondPlayer = "human";
    if (args.length >= 1) {
      firstPlayer = args[0];
    }
    if (args.length >= 2) {
      secondPlayer = args[1];
    }
    TTGModel<SimpleCard> model = new SoloTTGModel(
        "src/hardboard.config",
        "src/largeCardBase.config");
    model.startGame();
    ThreeTriosGUI viewPlayer1 = new ThreeTriosGUI(model);
    ThreeTriosGUI viewPlayer2 = new ThreeTriosGUI(model);
    Player player1 = createPlayer(model, PlayerColor.Red, firstPlayer);
    Player player2 = createPlayer(model, PlayerColor.Blue, secondPlayer);
    TTGController controller1 = new TTGController(model, viewPlayer1, player1);
    TTGController controller2 = new TTGController(model, viewPlayer2, player2);
    controller1.machinePlay();
    controller1.goPlay();
    controller2.goPlay();
  }

  private static Player createPlayer(TTGModel<SimpleCard> model,
                                     PlayerColor color, String playerType) {
    switch (playerType.toLowerCase()) {
      case "human":
        return new HumanPlayer(model, color, null);
      case "strategy1":
        return new MachinePlayer(model, color, new MaxFlippedStrategy());
      case "strategy2":
        return new MachinePlayer(model, color, new CornerStrategy());
      default:
        throw new IllegalArgumentException("Please specify a known player.");
    }
  }
}

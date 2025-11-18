import cs3500.threetrios.HumanPlayer;
import cs3500.threetrios.MachinePlayer;
import cs3500.threetrios.Player;
import cs3500.threetrios.model.GridCells;
import cs3500.threetrios.model.MaxFlippedStrategy;
import cs3500.threetrios.model.PlayerColor;
import cs3500.threetrios.model.PlayerType;
import cs3500.threetrios.model.SimpleCard;
import cs3500.threetrios.model.SoloTTGModel;
import cs3500.threetrios.model.TTGModel;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;
import org.junit.Test;

/**
 * This is a test for the Player
 * and runs the different kinds of
 * Player objects.
 */
public class PlayerTests {

  @Test
  public void testPlayerTypeValue() {
    GridCells[][] grid = new GridCells[3][3];
    List<SimpleCard> blueHand = new ArrayList<>();
    List<SimpleCard> redHand = new ArrayList<>();
    TTGModel<SimpleCard> model = new SoloTTGModel(grid, blueHand, redHand);
    Player player = new HumanPlayer(model, PlayerColor.Blue, new MaxFlippedStrategy());
    Assert.assertEquals(PlayerType.Human, player.getPlayerType());
  }

  @Test
  public void testHumanPlayerColorValue() {
    GridCells[][] grid = new GridCells[3][3];
    List<SimpleCard> blueHand = new ArrayList<>();
    List<SimpleCard> redHand = new ArrayList<>();
    TTGModel<SimpleCard> model = new SoloTTGModel(grid, blueHand, redHand);
    Player player = new HumanPlayer(model, PlayerColor.Blue, null);
    Assert.assertEquals(PlayerColor.Blue, player.getPlayerColor());
  }

  @Test
  public void testHumanPlayerTypeValue() {
    GridCells[][] grid = new GridCells[3][3];
    List<SimpleCard> blueHand = new ArrayList<>();
    List<SimpleCard> redHand = new ArrayList<>();
    TTGModel<SimpleCard> model = new SoloTTGModel(grid, blueHand, redHand);
    Player player = new HumanPlayer(model, PlayerColor.Blue, null);
    Assert.assertEquals(PlayerType.Human, player.getPlayerType());
  }

  @Test
  public void testMachinePlayerTypeValue() {
    GridCells[][] grid = new GridCells[3][3];
    List<SimpleCard> blueHand = new ArrayList<>();
    List<SimpleCard> redHand = new ArrayList<>();
    TTGModel<SimpleCard> model = new SoloTTGModel(grid, blueHand, redHand);
    Player player = new MachinePlayer(model, PlayerColor.Blue, new MaxFlippedStrategy());
    Assert.assertEquals(PlayerType.Machine, player.getPlayerType());
  }

  @Test
  public void testMachinePlayerColorValue() {
    GridCells[][] grid = new GridCells[3][3];
    List<SimpleCard> blueHand = new ArrayList<>();
    List<SimpleCard> redHand = new ArrayList<>();
    TTGModel<SimpleCard> model = new SoloTTGModel(grid, blueHand, redHand);
    Player player = new HumanPlayer(model, PlayerColor.Blue, new MaxFlippedStrategy());
    Assert.assertEquals(PlayerColor.Blue, player.getPlayerColor());
  }
}

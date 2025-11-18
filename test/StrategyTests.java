import cs3500.threetrios.model.Coord;
import cs3500.threetrios.model.CornerStrategy;
import cs3500.threetrios.model.MaxFlippedStrategy;
import cs3500.threetrios.model.PlayerColor;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

import org.junit.Assert;

import static org.junit.Assert.assertEquals;


import org.junit.Test;

/**
 * This is the test of the strategies(Corner and MaxFlipped Strategy)
 * using the mock we created.
 */
public class StrategyTests {

  @Test
  public void testMaxFlippedStrategy() throws IOException {
    SoloTTGMockModel m = new SoloTTGMockModel();
    m.startGame();
    m.placeCard(0, 0, 1);
    m.placeCard(1, 0, 1);
    m.placeCard(1, 1, 0);

    MaxFlippedStrategy strategy = new MaxFlippedStrategy();
    Coord move = strategy.chooseMove(m, PlayerColor.Red);

    assertEquals(0, move.getRow());
    assertEquals(1, move.getCol());
    assertEquals(0, move.getHandIdx());
  }

  @Test
  public void noValidMovesLeft() throws IOException {
    SoloTTGMockModel m = new SoloTTGMockModel();
    m.startGame();
    m.placeCard(0, 0, 0);
    m.placeCard(0, 1, 1);
    m.placeCard(0, 2, 0);
    m.placeCard(1, 0, 0);
    m.placeCard(1, 1, 1);
    m.placeCard(1, 2, 0);
    m.placeCard(2, 0, 1);
    m.placeCard(2, 1, 1);
    m.placeCard(2, 2, 0);

    MaxFlippedStrategy strategy = new MaxFlippedStrategy();

    Assert.assertNull(strategy.chooseMove(m, PlayerColor.Red));
  }

  @Test(expected = IllegalArgumentException.class)
  public void testNullModel() throws IOException {
    SoloTTGMockModel m = new SoloTTGMockModel();
    m.startGame();
    m.placeCard(0, 0, 1);
    m.placeCard(1, 0, 1);
    m.placeCard(1, 0, 0);

    MaxFlippedStrategy strategy = new MaxFlippedStrategy();
    strategy.chooseMove(null, PlayerColor.Red);
  }

  @Test
  public void testAfterOneCardHasBeenPlaced() throws IOException {
    SoloTTGMockModel m = new SoloTTGMockModel();
    m.startGame();
    m.placeCard(0, 1, 0);

    MaxFlippedStrategy strategy = new MaxFlippedStrategy();
    assertEquals(new Coord(0, 0, 0), strategy.chooseMove(m, PlayerColor.Red));
  }

  @Test
  public void testCornerStrategyWithOnlyOneCardPlaced() throws IOException {
    SoloTTGMockModel m = new SoloTTGMockModel();
    m.startGame();
    m.placeCard(0, 1, 0);

    CornerStrategy strategy = new CornerStrategy();
    assertEquals(new Coord(0, 0, 0), strategy.chooseMove(m, PlayerColor.Red));
  }

  @Test
  public void testCornerStrategyWithThreeCornersFilled() throws IOException {
    SoloTTGMockModel m = new SoloTTGMockModel();
    m.startGame();
    m.placeCard(0, 2, 0);
    m.placeCard(2, 0, 1);
    m.placeCard(2, 2, 0);

    CornerStrategy strategy = new CornerStrategy();
    assertEquals(new Coord(0, 0, 0), strategy.chooseMove(m, PlayerColor.Red));
  }

  @Test
  public void testNoValidMovesAvailable() throws IOException {
    SoloTTGMockModel m = new SoloTTGMockModel();
    m.startGame();
    m.placeCard(0, 0, 0);
    m.placeCard(0, 1, 1);
    m.placeCard(0, 2, 0);
    m.placeCard(1, 0, 0);
    m.placeCard(1, 1, 1);
    m.placeCard(1, 2, 0);
    m.placeCard(2, 0, 1);
    m.placeCard(2, 1, 1);
    m.placeCard(2, 2, 0);
    CornerStrategy strategy = new CornerStrategy();
    Assert.assertNull(strategy.chooseMove(m, PlayerColor.Red));
  }

  @Test
  public void testNoValidCorners() throws IOException {
    SoloTTGMockModel m = new SoloTTGMockModel();
    m.startGame();
    m.placeCard(0, 0, 0);
    m.placeCard(0, 2, 0);
    m.placeCard(2, 0, 0);
    m.placeCard(2, 2, 0);
    CornerStrategy strategy = new CornerStrategy();
    Assert.assertNull(strategy.chooseMove(m, PlayerColor.Red));
  }

  @Test
  public void testTieScenarioWithMoves() throws IOException {
    SoloTTGMockModel m = new SoloTTGMockModel();
    m.startGame();
    m.placeCard(0, 1, 0);

    CornerStrategy strategyCorner = new CornerStrategy();
    Coord move1 = strategyCorner.chooseMove(m, PlayerColor.Red);

    MaxFlippedStrategy flippedStrategy = new MaxFlippedStrategy();
    Coord move2 = flippedStrategy.chooseMove(m, PlayerColor.Red);

    assertEquals(new Coord(0, 0, 0), move2);
  }

  @Test
  public void testMultipleBestMovesWithMaxFlippedStrategy() throws IOException {
    SoloTTGMockModel m = new SoloTTGMockModel();
    m.startGame();
    m.placeCard(0, 2, 0);
    m.placeCard(0, 0, 0);
    m.placeCard(2, 0, 0);
    m.placeCard(2, 2, 2);

    MaxFlippedStrategy strategy = new MaxFlippedStrategy();

    // there are multiple best moves with the max flipped strategy in this situation
    // so it goes to the uppermost left
    Coord move = strategy.chooseMove(m, PlayerColor.Red);
    assertEquals(new Coord(0, 0, 0), move);

  }

  @Test
  public void testCornerStrategyChecksAllCornersOfGrid() throws FileNotFoundException {
    SoloTTGMockModel m = new SoloTTGMockModel();
    m.startGame();
    CornerStrategy strategy = new CornerStrategy();
    strategy.chooseMove(m, PlayerColor.Red);
    List<Coord> cornerCoordinates = m.getCornerCoordinates();
    List<Coord> expectedCoordinates = List.of(
        new Coord(0, 0, -1),
        new Coord(0, 2, -1),
        new Coord(2, 0, -1),
        new Coord(2, 2, -1)
    );
    for (Coord coord : expectedCoordinates) {
      Assert.assertTrue("Checking Corner Coordinate to " +
              "see if they are in expected corner " +
              "coordinates" + coord,
          cornerCoordinates.contains(coord));
    }
  }

  @Test
  public void testCornerStrategyChecksAvailableCorners() throws IOException {
    SoloTTGMockModel m = new SoloTTGMockModel();
    m.startGame();
    m.placeCard(0, 0, 0);
    m.placeCard(0, 2, 2);
    m.placeCard(2, 0, 0);
    CornerStrategy strategy = new CornerStrategy();
    strategy.chooseMove(m, PlayerColor.Red);
    List<Coord> cornerCoordinates = m.getCornerCoordinates();
    List<Coord> expectedCoordinates = List.of(
        new Coord(2, 2, -1)
    );
    for (Coord coord : expectedCoordinates) {
      Assert.assertTrue("Checking Corner Coordinate to " +
          "and looking for open coordinate" + coord, cornerCoordinates.contains(coord));
    }
  }

  @Test
  public void testCornerStrategyNoValidMoves() throws IOException {
    SoloTTGMockModel m = new SoloTTGMockModel();
    m.startGame();
    m.placeCard(0, 0, 0);
    m.placeCard(0, 2, 2);
    m.placeCard(2, 0, 0);
    m.placeCard(2, 2, 0);
    CornerStrategy strategy = new CornerStrategy();
    Coord move = strategy.chooseMove(m, PlayerColor.Red);
    assertEquals(new Coord(0, 1, 0), move);
  }

  @Test
  public void testMaxFlippedStrategyWithNoCardsOnTheBoard() throws FileNotFoundException {
    SoloTTGMockModel m = new SoloTTGMockModel();
    m.startGame();
    MaxFlippedStrategy strategy = new MaxFlippedStrategy();
    Coord move = strategy.chooseMove(m, PlayerColor.Red);

    assertEquals(new Coord(0, 0, 0), move);
  }

  @Test
  public void testCornerStrategyWithNoCardsOnTheBoard() throws FileNotFoundException {
    SoloTTGMockModel m = new SoloTTGMockModel();
    m.startGame();
    CornerStrategy strategy = new CornerStrategy();
    m.getGridCell(0, 0);
    m.getGridCell(0, 2);
    m.getGridCell(2, 0);
    m.getGridCell(2, 2);
    Coord move = strategy.chooseMove(m, PlayerColor.Red);

    assertEquals(new Coord(0, 0, 0), move);
  }

  @Test
  public void lookAtAllCornersAndReturnBestMove() throws FileNotFoundException {
    SoloTTGMockModel m = new SoloTTGMockModel();
    m.startGame();
    CornerStrategy strategy = new CornerStrategy();
    strategy.chooseMove(m, PlayerColor.Red);
    List<Coord> cornerCoordinates = m.getCornerCoordinates();
    List<Coord> expectedCoordinates = List.of(
        new Coord(0, 0, -1),
        new Coord(0, 2, -1),
        new Coord(2, 0, -1),
        new Coord(2, 2, -1)
    );
    for (Coord coord : expectedCoordinates) {
      Assert.assertTrue("Checking Corner Coordinate to " +
          "and looking for open coordinate" + coord, cornerCoordinates.contains(coord));
    }
    Coord move = strategy.chooseMove(m, PlayerColor.Red);
    Assert.assertEquals(new Coord(0, 0, 0), move);
  }

  @Test
  public void testCornerStrategy() throws IOException {
    Appendable ap = new StringBuilder();
    SoloTTGMockModel m = new SoloTTGMockModel(ap);
    m.startGame();
    m.placeCard(0, 0, 1);
    m.placeCard(1, 0, 1);
    m.placeCard(1, 1, 0);

    CornerStrategy strategy = new CornerStrategy();
    Coord move = strategy.chooseMove(m, PlayerColor.Blue);

    assertEquals(2, move.getRow());
    assertEquals(2, move.getCol());
    assertEquals(0, move.getHandIdx());
  }


}

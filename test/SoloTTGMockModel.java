import cs3500.threetrios.model.Cells;
import cs3500.threetrios.model.Coord;
import cs3500.threetrios.model.DeckCreator;
import cs3500.threetrios.model.GridCells;
import cs3500.threetrios.model.GridCreator;
import cs3500.threetrios.model.PlayerColor;
import cs3500.threetrios.model.SimpleCard;
import cs3500.threetrios.model.TTGModel;
import cs3500.threetrios.view.Features;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * This is the mock model used for testing the Corner Strategy
 * and MaxFlippedStrategy.
 */
public class SoloTTGMockModel implements TTGModel<SimpleCard> {
  private GridCells[][] grid;
  private final List<SimpleCard> hand1 = new ArrayList<>();
  private final List<SimpleCard> hand2 = new ArrayList<>();

  private final List<Coord> cornerCoordinates = new ArrayList<>();
  private Appendable log;

  /**
   * Constructor for SoloTTGMockModel.
   *
   * @param log that takes in input.
   */
  public SoloTTGMockModel(Appendable log) {
    this.log = log;
  }

  public SoloTTGMockModel() {
    //default constructor
  }

  /**
   * This is the getter method for the cornerCoordinates.
   */
  public List<Coord> getCornerCoordinates() {
    return cornerCoordinates;
  }

  @Override
  public boolean isGameOver() {
    return false;
  }

  @Override
  public int getGridRowLength() {
    return 3;
  }

  @Override
  public int getGridColumnLength() {
    return 3;
  }

  @Override
  public GridCells getGridCell(int row, int col) {
    String state;
    if (grid[row][col].getCell() == Cells.Unfilled) {
      state = "Empty";
    } else if (grid[row][col].getCell() == Cells.Block) {
      state = "Blocked";
    } else {
      state = "Filled";
    }
    try {
      log.append("Checking cell coordinate: " + row + col).
          append(String.valueOf(row)).
          append(String.valueOf(col)).
          append(state);
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
    return grid[row][col];
  }

  @Override
  public List<SimpleCard> getHandByPlayerTurn() {
    return null;
  }

  @Override
  public List<SimpleCard> getHand(PlayerColor playerColor) {
    return hand1;
  }

  @Override
  public PlayerColor gameWinner() {
    return null;
  }

  @Override
  public PlayerColor getTurn() {
    return null;
  }

  @Override
  public int getPlayerScore(PlayerColor playerColor) {
    return 0;
  }

  @Override
  public GridCells[][] getCopyOfGrid() {
    return grid;
  }

  @Override
  public void refreshView() {
    //leave empty
  }

  @Override
  public void displayTurn() {
    //leave empty
  }

  @Override
  public void startGame() throws FileNotFoundException {
    GridCreator gridCreator = new GridCreator();
    grid = gridCreator.buildGrid("src/cs3500/threetrios/MaxFlipped3x3");
    DeckCreator createdDeck = new DeckCreator();
    List<SimpleCard> deck = createdDeck.buildDeck("src/cs3500/threetrios/MaxFlippedCards1");
    int count = 0;
    while (!deck.isEmpty() && count < 9) {
      hand1.add(deck.remove(0));
      count++;
    }
    if (!deck.isEmpty()) {
      hand2.add(deck.remove(0));
    }
  }

  @Override
  public void placeCard(int row, int col, int handIdx) {
    if (row > getGridRowLength() || getGridColumnLength() > getGridColumnLength()) {
      throw new IllegalArgumentException("Not a valid coordinate");
    }
    if (grid[row][col].getCell() == Cells.Unfilled) {
      grid[row][col].setCard(hand1.get(handIdx));
      grid[row][col].setCell(Cells.Filled);
    }
    try {
      log.append("Row: ").append(String.valueOf(row)).append("Col: ").append(String.valueOf(col));
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  @Override
  public void addListeners(Features features) {
    //leave empty
  }
}

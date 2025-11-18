package cs3500.threetrios.model;

import cs3500.threetrios.view.Features;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * The model class implements the TTGModel class
 * implementing the behaviors and needed methods for the
 * ThreeTrios game.
 */
public class SoloTTGModel implements TTGModel<SimpleCard>, ModelFeatures {
  private final GridCells[][] grid;
  private boolean gameOver;
  private boolean gameStarted;
  private final List<SimpleCard> playerBlueHand;
  private final List<SimpleCard> playerRedHand;
  private List<SimpleCard> deck;
  private GameState state;
  private boolean turn;
  private Queue<Pair> flippedCards;
  private int row;
  private int col;
  private final List<Features> featuresListeners = new ArrayList<>();

  public int getTotalFlippedCards() {
    return totalFlippedCards;
  }

  private int totalFlippedCards;

  /**
   * SoloTTGModel constructor that creates the grid and deck
   * from file paths to text files through
   * their respective creator classes.
   *
   * @param gridPath represents the path to the file holding the outline of the grid.
   * @param deckPath represents the outline of the cards in the deck.
   * @throws FileNotFoundException if file doesn't exist.
   */
  public SoloTTGModel(String gridPath, String deckPath) throws FileNotFoundException {
    GridCreator gridCreator = new GridCreator();
    grid = gridCreator.buildGrid(gridPath);
    DeckCreator deckCreator = new DeckCreator();
    try {
      deck = deckCreator.buildDeck(deckPath);
    } catch (NullPointerException e) {
      throw new IllegalArgumentException("Null deck");
    }
    playerBlueHand = new ArrayList<>();
    playerRedHand = new ArrayList<>();
    gameOver = false;
    gameStarted = false;
    turn = false;
    state = null;
  }

  /**
   * This is the SoloTTGModel constructor.
   */
  public SoloTTGModel(GridCells[][] grid, List<SimpleCard> playerBlueHand,
                      List<SimpleCard> playerRedHand) {
    this.grid = grid;
    this.playerBlueHand = playerBlueHand;
    this.playerRedHand = playerRedHand;
    gameStarted = true;
    state = GameState.Start;
  }

  @Override
  public void addListeners(Features features) {
    this.featuresListeners.add(features);
  }

  @Override
  public void startGame() {
    if (gameStarted) {
      throw new IllegalStateException("Game has already started.");
    } else {
      gameStarted = true;
      state = GameState.Start;
    }

    if (deck == null) {
      throw new IllegalArgumentException("Deck is null");
    }

    if (deck.isEmpty()) {
      throw new IllegalArgumentException("Deck is empty");
    }


    int cardNum = 0;

    for (GridCells[] gridCells : grid) {
      for (int j = 0; j < grid[0].length; j++) {
        if (gridCells[j].getCell() == Cells.Unfilled) {
          cardNum++;
        }
      }
    }

    if (cardNum % 2 == 0) {
      throw new IllegalArgumentException("Even number of cells");
    }

    if (deck.size() < cardNum + 1) {
      throw new IllegalArgumentException("Too few cards");
    }

    for (int i = 0; i < cardNum + 1; i++) {
      SimpleCard card = deck.get(0);
      if (i % 2 == 0) {
        card.setPlayer(PlayerColor.Red);
        playerRedHand.add(card);
      } else {
        card.setPlayer(PlayerColor.Blue);
        playerBlueHand.add(card);
      }
      deck.remove(0);
    }

  }

  @Override
  public void placeCard(int row, int col, int handIdx) {
    if (state == null) {
      throw new IllegalStateException("Game hasn't started");
    }

    if (state == GameState.End) {
      throw new IllegalStateException("Game is over");
    }

    if (state == GameState.Place) {
      throw new IllegalArgumentException("Player turn is not over");
    }

    try {
      GridCells gridCells = grid[row][col];
    } catch (IndexOutOfBoundsException e) {
      throw new IllegalArgumentException("Not a valid position");
    }

    if (grid[row][col].getCell() == Cells.Filled || grid[row][col].getCell() == Cells.Block) {
      throw new IllegalArgumentException("Cannot play to filled cell or hole");
    }


    if (!turn) {
      if (handIdx > playerRedHand.size()) {
        throw new IllegalArgumentException("Index out of range");
      }
      grid[row][col].setCard(playerRedHand.get(handIdx));
      grid[row][col].setCell(Cells.Filled);
      playerRedHand.remove(handIdx);
    } else {
      if (handIdx > playerBlueHand.size()) {
        throw new IllegalArgumentException("Index out of range");
      }
      grid[row][col].setCard(playerBlueHand.get(handIdx));
      grid[row][col].setCell(Cells.Filled);
      playerBlueHand.remove(handIdx);
    }

    this.row = row;
    this.col = col;

    state = GameState.Place;
    battle();
    refreshView();
    for (Features features : featuresListeners) {
      features.machinePlay();
    }

    displayTurn();
  }


  private void battle() {
    if (state == null) {
      throw new IllegalStateException("Game hasn't started");
    }
    if (state == GameState.End) {
      throw new IllegalStateException("Game is over");
    }

    if (state == GameState.Battle) {
      throw new IllegalArgumentException("Cannot battle twice");
    }
    PlayerColor currentColor = getTurn();
    flippedCards = new LinkedList<>();
    totalFlippedCards = 0;
    battleByGrid(row, col, currentColor);
    while (!flippedCards.isEmpty()) {
      totalFlippedCards++;
      Pair pair = flippedCards.poll();
      battleByGrid(pair.getFirst(), pair.getSecond(), currentColor);
    }
    turn = !turn;
    state = GameState.Battle;
  }

  @Override
  public GridCells[][] getCopyOfGrid() {
    GridCells[][] newGrid = new GridCells[getGridRowLength()][getGridColumnLength()];
    for (int i = 0; i < getGridRowLength(); i++) {
      for (int j = 0; j < getGridColumnLength(); j++) {
        newGrid[i][j] = getGridCell(i, j).copyOfGridCell();
      }
    }
    return newGrid;
  }

  @Override
  public void refreshView() {
    for (Features features : featuresListeners) {
      features.refresh();
    }
  }

  @Override
  public void displayTurn() {
    for (Features features : featuresListeners) {
      features.displayTurn(turn);
    }
  }

  private void battleByGrid(int row, int col, PlayerColor color) {
    GridCells cell = getGridCell(row, col);
    GridCells rightCell = getGridCell(row, col + 1);
    GridCells leftCell = null;
    GridCells topCell = null;
    if (col > 0) {
      leftCell = getGridCell(row, col - 1);
    }
    if (row > 0) {
      topCell = getGridCell(row - 1, col);
    }
    GridCells bottomCell = getGridCell(row + 1, col);
    if (cell != null) {
      if (rightCell != null && rightCell.getCell() == Cells.Filled &&
          rightCell.getCard().getPlayer() != color) {
        if (cell.getCard().getEast() > rightCell.getCard().getWest()) {
          rightCell.getCard().setPlayer(color);
          flippedCards.add(new Pair(row, col + 1));
        }
      }
      if (leftCell != null && leftCell.getCell() == Cells.Filled
          && leftCell.getCard().getPlayer() != color) {
        if (cell.getCard().getWest() > leftCell.getCard().getEast()) {
          leftCell.getCard().setPlayer(color);
          flippedCards.add(new Pair(row, col - 1));
        }
      }
      if (topCell != null && topCell.getCell() == Cells.Filled
          && topCell.getCard().getPlayer() != color) {
        if (cell.getCard().getNorth() > topCell.getCard().getSouth()) {
          topCell.getCard().setPlayer(color);
          flippedCards.add(new Pair(row - 1, col));
        }
      }
      if (bottomCell != null && bottomCell.getCell() == Cells.Filled
          && bottomCell.getCard().getPlayer() != color) {
        if (cell.getCard().getSouth() > bottomCell.getCard().getNorth()) {
          bottomCell.getCard().setPlayer(color);
          flippedCards.add(new Pair(row + 1, col));
        }
      }
    }
  }

  @Override
  public GridCells getGridCell(int row, int col) {
    try {
      return grid[row][col];
    } catch (Exception ignore) {
      return null;
    }
  }

  @Override
  public List<SimpleCard> getHandByPlayerTurn() {
    if (state == null) {
      throw new IllegalStateException("Game hasn't started");
    }
    if (getTurn().equals(PlayerColor.Blue)) {
      List<SimpleCard> list = new ArrayList<>();
      for (SimpleCard simpleCard : playerBlueHand) {
        list.add(new SimpleCard(simpleCard));
      }
      return list;
    } else {
      List<SimpleCard> list = new ArrayList<>();
      for (SimpleCard simpleCard : playerRedHand) {
        list.add(new SimpleCard(simpleCard));
      }

      return list;
    }
  }

  @Override
  public List<SimpleCard> getHand(PlayerColor playerColor) {
    if (state == null) {
      throw new IllegalStateException("Game hasn't started");
    }
    List<SimpleCard> list = new ArrayList<>();
    if (playerColor.equals(PlayerColor.Blue)) {
      for (SimpleCard simpleCard : playerBlueHand) {
        list.add(new SimpleCard(simpleCard));
      }
    } else {
      for (SimpleCard simpleCard : playerRedHand) {
        list.add(new SimpleCard(simpleCard));
      }

    }
    return list;
  }

  @Override
  public boolean isGameOver() {
    if (state == null) {
      throw new IllegalStateException("Game hasn't started");
    }
    gameOver = true;
    for (GridCells[] gridCells : grid) {
      for (int j = 0; j < grid[0].length; j++) {
        if (gridCells[j].getCell() == Cells.Unfilled) {
          gameOver = false;
          break;
        }
      }
      if (!gameOver) {
        break;
      }
    }
    if (gameOver) {
      state = GameState.End;
    }
    return gameOver;
  }

  @Override
  public PlayerColor gameWinner() {
    if (state == null) {
      throw new IllegalStateException("Game hasn't started");
    }

    int redCount = 0;
    int blueCount = 0;
    if (!isGameOver()) {
      throw new IllegalStateException("Game is not over.");
    } else {
      for (GridCells[] gridCells : grid) {
        for (int j = 0; j < grid[0].length; j++) {
          if (gridCells[j].getCell() == Cells.Filled) {
            if (gridCells[j].getCard().getPlayer() == PlayerColor.Blue) {
              blueCount++;
            } else {
              redCount++;
            }
          }
        }
      }
      if (redCount > blueCount) {
        return PlayerColor.Red;
      } else {
        return PlayerColor.Blue;
      }
    }
  }

  @Override
  public PlayerColor getTurn() {
    if (turn) {
      return PlayerColor.Blue;
    } else {
      return PlayerColor.Red;
    }
  }

  @Override
  public int getPlayerScore(PlayerColor playerColor) {
    int score = 0;
    if (PlayerColor.Blue.equals(playerColor)) {
      score = playerBlueHand.size();
    } else {
      score = playerRedHand.size();
    }
    for (int i = 0; i < getGridRowLength(); i++) {
      for (int j = 0; j < getGridColumnLength(); j++) {
        GridCells gridCells = grid[i][j];
        if (gridCells.getCard() != null && playerColor.equals(gridCells.getCard().getPlayer())) {
          score++;
        }
      }
    }
    return score;
  }

  @Override
  public int getGridRowLength() {
    return grid.length;
  }

  @Override
  public int getGridColumnLength() {
    if (grid.length > 0) {
      return grid[0].length;
    } else {
      return 0;
    }
  }
}

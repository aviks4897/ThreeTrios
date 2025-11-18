package cs3500.threetrios.provider.model;

import java.util.List;

import cs3500.threetrios.model.ReadOnlyTTGModel;
import cs3500.threetrios.model.SimpleCard;

public class ModelAdapter implements ReadOnlyThreeTriosModel{

  private ReadOnlyTTGModel<SimpleCard> adapter;

  public ModelAdapter(ReadOnlyTTGModel<SimpleCard> adapter){
    this.adapter = adapter;
  }

  @Override
  public List<Cell> grid() {
    return List.of();
  }

  @Override
  public int gridSize() {
    return 0;
  }

  @Override
  public List<Card> cards() {
    return List.of();
  }

  @Override
  public Player currPlayer() {
    return null;
  }

  @Override
  public int numRows() {
    return 0;
  }

  @Override
  public int numCols() {
    return 0;
  }

  @Override
  public Card cellContents(int row, int col) {
    return null;
  }

  @Override
  public List<Card> playerHand(PlayerColor color) {
    return List.of();
  }

  @Override
  public int playerScore(PlayerColor color) {
    return 0;
  }

  @Override
  public PlayerColor playerOwner(int row, int col) {
    return null;
  }

  @Override
  public boolean canPlay(int row, int col) {
    return false;
  }

  @Override
  public int battleCount(int cardIdx, int row, int col) {
    return 0;
  }

  @Override
  public boolean isGameOver() {
    return false;
  }

  @Override
  public Player winner() {
    return null;
  }
}

package cs3500.threetrios.model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * This is the CornerStrategy class. It is in charge of
 * determining the move to place a card in the corner.
 */
public class CornerStrategy implements Strategy {

  @Override
  public Coord chooseMove(TTGModel<SimpleCard> model, PlayerColor forWhom) {
    List<SimpleCard> playerHand = model.getHand(forWhom);
    Map<Integer, Coord> map = new HashMap<>();
    buildHighestValue(model, map, playerHand, 0, 0,
        "East", "South");
    buildHighestValue(model, map, playerHand, 0,
        model.getGridColumnLength() - 1,
        "West", "South");
    buildHighestValue(model, map, playerHand,
        model.getGridRowLength() - 1, 0,
        "East", "North");
    buildHighestValue(model, map, playerHand,
        model.getGridRowLength() - 1,
        model.getGridColumnLength() - 1,
        "West", "North");
    int highestKey = 0;
    for (int key : map.keySet()) {
      if (key > highestKey) {
        highestKey = key;
      }
    }
    return map.get(highestKey);
  }

  private void buildHighestValue(TTGModel<SimpleCard> model,
                                 Map<Integer, Coord> map,
                                 List<SimpleCard> playerHand,
                                 int row, int col,
                                 String direction1, String direction2) {
    GridCells cell = model.getGridCell(row, col);
    if (cell != null && !cell.getCell().equals(Cells.Block) &&
        cell.getCell().equals(Cells.Unfilled)) {
      int highestValue = -1;
      int cardIdx = 0;
      for (SimpleCard card : playerHand) {
        int cardValue = getCardValueByDirection(card, direction1) +
            getCardValueByDirection(card, direction2);
        if (cardValue != highestValue) {
          map.put(cardValue, new Coord(row, col, cardIdx));
        }
        if (cardValue > highestValue) {
          highestValue = cardValue;
        }
        cardIdx++;
      }
    }
  }

  private int getCardValueByDirection(SimpleCard card, String direction) {
    if (direction.equalsIgnoreCase("NORTH")) {
      return card.getNorth();
    }
    if (direction.equalsIgnoreCase("SOUTH")) {
      return card.getSouth();
    }
    if (direction.equalsIgnoreCase("EAST")) {
      return card.getEast();
    }
    if (direction.equalsIgnoreCase("WEST")) {
      return card.getWest();
    }
    return 0;
  }
}

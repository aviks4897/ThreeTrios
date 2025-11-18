package cs3500.threetrios.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * This is the class for the MaxFlipped Strategy.
 * It provides the implementation to determine which
 * coordinate on the board paired with whichever hand index value
 * produces the most number of flipped cards.
 */
public class MaxFlippedStrategy implements Strategy {
  @Override
  public Coord chooseMove(TTGModel<SimpleCard> model, PlayerColor forWhom) {
    if (model == null) {
      throw new IllegalArgumentException();
    }
    Map<Integer, Coord> map = new HashMap<>();
    List<SimpleCard> playerHand = model.getHand(forWhom);
    int maxCardsFlipped = -1;
    for (int cardIdx = 0; cardIdx < playerHand.size() - 1; cardIdx++) {
      for (int i = 0; i < model.getGridRowLength(); i++) {
        for (int j = 0; j < model.getGridColumnLength(); j++) {
          GridCells[][] grid = model.getCopyOfGrid();
          GridCells gridCells = grid[i][j];
          if (gridCells != null && !gridCells.getCell().equals(Cells.Block) &&
              gridCells.getCell().equals(Cells.Unfilled)) {
            List<SimpleCard> blueHand = new ArrayList<>(model.getHand(PlayerColor.Blue));
            List<SimpleCard> redHand = new ArrayList<>(model.getHand(PlayerColor.Red));
            SoloTTGModel clonedModel = new SoloTTGModel(grid, blueHand,
                redHand);
            clonedModel.placeCard(i, j, cardIdx);
            if (maxCardsFlipped != clonedModel.getTotalFlippedCards()) {
              map.put(clonedModel.getTotalFlippedCards(), new Coord(i, j, cardIdx));
            }
            if (clonedModel.getTotalFlippedCards() > maxCardsFlipped) {
              maxCardsFlipped = clonedModel.getTotalFlippedCards();
            }
          }
        }
      }
    }
    return map.get(maxCardsFlipped);
  }
}

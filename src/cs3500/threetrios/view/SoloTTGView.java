package cs3500.threetrios.view;

import cs3500.threetrios.model.Cells;
import cs3500.threetrios.model.GridCells;
import cs3500.threetrios.model.ReadOnlyTTGModel;
import cs3500.threetrios.model.SimpleCard;

import java.util.List;

/**
 * This class implements the TTGView which
 * allows for the user to view the current game state.
 */
public class SoloTTGView implements TTGView {
  private final ReadOnlyTTGModel<?> ttgModel;
  private final Appendable appendable;

  public SoloTTGView(ReadOnlyTTGModel<?> ttgModel) {
    this.ttgModel = ttgModel;
    appendable = new StringBuilder();
  }

  public SoloTTGView(ReadOnlyTTGModel<?> ttgModel, Appendable appendable) {
    this.ttgModel = ttgModel;
    this.appendable = appendable;
  }

  @Override
  public String toString() {
    if (ttgModel == null) {
      throw new IllegalStateException("The model has not been initialized yet.");
    }
    StringBuilder string = new StringBuilder();
    string.append("Player: ").append(ttgModel.getTurn().toString().toUpperCase());
    string.append("\n");
    for (int i = 0; i < ttgModel.getGridRowLength(); i++) {
      for (int j = 0; j < ttgModel.getGridColumnLength(); j++) {
        GridCells cell = ttgModel.getGridCell(i, j);
        if (cell.getCell() == Cells.Filled) {
          string.append(cell.getCard().getPlayer().toString().charAt(0));
        } else if (cell.getCell() == Cells.Unfilled) {
          string.append("_");
        } else if (cell.getCell() == Cells.Block) {
          string.append(" ");
        }
      }
      string.append("\n");
    }
    string.append("Hand:");
    List<?> currentPlayerHand = ttgModel.getHandByPlayerTurn();
    for (Object card : currentPlayerHand) {
      if (card instanceof SimpleCard) {
        string.append("\n");
        string.append(card);
      }
    }
    return string.toString();
  }
}

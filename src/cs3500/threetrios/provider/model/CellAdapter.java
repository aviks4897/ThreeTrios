package cs3500.threetrios.provider.model;

import cs3500.threetrios.model.Cells;
import cs3500.threetrios.model.GridCells;
import cs3500.threetrios.model.SimpleCard;

public class CellAdapter implements Cell{
  private GridCells cell;

  public CellAdapter(GridCells cell){
    this.cell = cell;
  }
  @Override
  public boolean isEmpty() {
    return cell.getCell() != Cells.Filled && cell.getCell() != Cells.Block;
  }

  @Override
  public boolean isCardCell() {
    return cell.getCell() == Cells.Filled || cell.getCell() == Cells.Unfilled;
  }

  @Override
  public void assignCard(Card cardToPlay) {
    cell.setCard((SimpleCard) cardToPlay);
  }

  @Override
  public Card card() {
    return (Card) cell.getCard();
  }
}

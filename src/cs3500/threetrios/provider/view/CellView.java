package cs3500.threetrios.provider.view;

/**
 * Represents the view for a cell in the grid for a game of ThreeTrios. The cell can be empty,
 * a hole, or have a card played to it.
 */
public class CellView extends AbstractCellCardView {

  /**
   * Constructor for CellView.
   * @param top top coordinate of the cell.
   * @param left left coordinate of the cell.
   * @param width width of the cell.
   */
  public CellView(int top, int left, int width) {
    super(top, left, width, width);
  }

}

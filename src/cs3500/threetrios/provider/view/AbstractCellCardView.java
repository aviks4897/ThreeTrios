package cs3500.threetrios.provider.view;

import java.awt.*;
import java.awt.geom.Path2D;

import cs3500.threetrios.provider.model.Card;

/**
 * Represents the view for a cell in the grid for a game of ThreeTrios. Abstract class
 * extended by CardView and CellView.
 */
public abstract class AbstractCellCardView extends Path2D.Double implements ThreeTriosCellView {
  protected final double top;
  protected final double left;
  protected final double width;
  protected final double height;

  /**
   * Constructor for AbstractCellCardView.
   * @param top top coordinate of the cell/card is.
   * @param left left coordinate of the cell/card.
   * @param width the width of the cell/card.
   * @param height the height of the cell/card.
   */
  public AbstractCellCardView(double top, double left, double width, double height) {
    this.top = top;
    this.left = left;
    this.width = width;
    this.height = height;
    this.drawCell();
  }

  /**
   * Draws a cell for the grid for a game of ThreeTrios.
   */
  protected void drawCell() {
    this.moveTo(left, top);

    this.lineTo(left + width, top);
    this.lineTo(left + width, top + height);
    this.lineTo(left, top + height);
    this.closePath();
  }

  @Override
  public void drawValues(Graphics2D g2d, Card card) {
    // only some subclasses need to have values drawn
  }
}

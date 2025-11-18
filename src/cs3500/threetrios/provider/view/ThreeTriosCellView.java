package cs3500.threetrios.provider.view;

import java.awt.*;

import cs3500.threetrios.provider.model.Card;

/**
 * Represents the view for a cell in the grid for a game of ThreeTrios.
 */
public interface ThreeTriosCellView {

  /**
   * Draws the values of a card if a cell has a card placed on it.
   * @param g2d Graphics object.
   * @param card card to be displayed.
   */
  void drawValues(Graphics2D g2d, Card card);
}

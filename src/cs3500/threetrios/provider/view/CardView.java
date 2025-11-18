package cs3500.threetrios.provider.view;

import java.awt.*;

import cs3500.threetrios.provider.model.AttackValue;
import cs3500.threetrios.provider.model.Card;

/**
 * Represents the view for a card in a game of ThreeTrios. Used to display a hand on
 * the grid and cards in the player's hands.
 */
public class CardView extends AbstractCellCardView {

  /**
   * Constructor for CardView.
   * @param top top coordinate of the card.
   * @param left left coordinate of the card.
   * @param width width of the card.
   * @param height height of the card.
   */
  public CardView(double top, double left, double width, double height) {
    super(top, left, width, height);
    this.drawCell();
  }

  @Override
  public void drawValues(Graphics2D g2d, Card card) {
    AttackValue north = card.north();
    AttackValue south = card.south();
    AttackValue east = card.east();
    AttackValue west = card.west();

    g2d.drawString(north.toString(), (int) (left + width / 2), (int) (top + height / 3));
    g2d.drawString(south.toString(), (int) (left + width / 2),
            (int) ((top + height) - (height / 15)));
    g2d.drawString(west.toString(), (int) (left + width / 15),
            (int) ((top + height) - (height / 3)));
    g2d.drawString(east.toString(), (int) (left + width / 1.2),
            (int) ((top + height) - (height / 3)));
  }
}

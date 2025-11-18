package cs3500.threetrios.provider.view;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.util.List;

import cs3500.threetrios.provider.model.Card;
import cs3500.threetrios.provider.model.PlayerColor;
import cs3500.threetrios.provider.model.ReadOnlyThreeTriosModel;
import cs3500.threetrios.provider.view.AbstractThreeTriosHand;
import cs3500.threetrios.provider.view.CardView;

/**
 * View for Red player of a ThreeTrios game. Displays the cards in the Red player's hand.
 */
public class ThreeTriosRedHand extends AbstractThreeTriosHand {

  /**
   * Constructor for ThreeTriosRedHand.
   * @param model game model used for this game.
   */
  public ThreeTriosRedHand(ReadOnlyThreeTriosModel model) {
    super(model);
    this.addMouseListener(new HandClickListenerRed());
  }

  @Override
  protected void paintComponent(Graphics g) {
    Graphics2D g2d = (Graphics2D)g.create();
    g2d.transform(getLogicalToPhysicalXForm());
    this.drawBoard(g2d);
  }

  @Override
  public void drawBoard(Graphics2D g2d) {
    List<Card> hand = this.model.playerHand(PlayerColor.Red);
    Dimension logicalDims = this.getLogicalDimensions();
    double height = logicalDims.getHeight() / hand.size();
    for (int row = 0; row < hand.size(); row++) {
      this.drawCard(g2d, hand.get(row), row * height, height, row == highlightRow);
    }
    this.refresh();
  }

  /**
   * Draws each card in the Red player's hand.
   * @param g2d Graphics object.
   * @param card that is being draw.
   * @param top where the top of the card should start
   * @param height height of the card.
   * @param highlight whether or not this card is clicked.
   */
  private void drawCard(Graphics2D g2d, Card card, double top, double height, boolean highlight) {
    Dimension logicalDims = this.getLogicalDimensions();
    CardView cardView = new CardView(top, 0.0, logicalDims.getWidth(), height);
    g2d.setColor(new Color(255, 153, 204));
    g2d.fill(cardView);
    if (highlight) {
      g2d.setColor(new Color(255, 0, 127));
    }
    else {
      g2d.setColor(new Color(255, 204, 229));
    }
    g2d.draw(cardView);
    g2d.setColor(Color.BLACK);
    Font font = new Font("Arial", Font.PLAIN, 10);
    g2d.setFont(font);

    cardView.drawValues(g2d, card);
  }

  @Override
  public AffineTransform getLogicalToModel() {
    List<Card> hand = this.model.playerHand(PlayerColor.Red);
    AffineTransform xform = new AffineTransform();
    Dimension logicalDims = getLogicalDimensions();
    xform.scale(1 / logicalDims.getWidth(), hand.size() / logicalDims.getHeight());
    return xform;
  }

  @Override
  public void toggleHighlight(int clickedRow) {
    if (highlightRow == clickedRow) {
      playerListener.selectCard(-1);
      highlightRow = -1;
    } else {
      playerListener.selectCard(clickedRow);
      highlightRow = clickedRow;
    }
  }

  @Override
  public void unhighlight() {
    highlightRow = -1;
  }

  private class HandClickListenerRed extends HandClickListener {
    @Override
    public void mouseClicked(MouseEvent e) {
      if (playerListener.color().equals(PlayerColor.Red) && playerListener.canClick() && !gameEnd
              && playerListener.currentTurn()) {
        AffineTransform physicalToLogical = getPhysicalToLogical();
        AffineTransform logicalToModel = getLogicalToModel();
        Point2D evtPt = e.getPoint();
        Point2D pt = physicalToLogical.transform(evtPt, null);
        logicalToModel.transform(pt, pt);
        int row = (int) pt.getY();
        toggleHighlight(row);
      }
    }
  }

}

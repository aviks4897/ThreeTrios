package cs3500.threetrios.provider.view;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.geom.AffineTransform;

import javax.swing.*;

import cs3500.threetrios.provider.model.ReadOnlyThreeTriosModel;
import cs3500.threetrios.provider.player.ThreeTriosPlayerActions;

/**
 * Displays the hands of the two players in a game of ThreeTrios.
 */
public abstract class AbstractThreeTriosHand extends JPanel implements ThreeTriosHand {

  protected ReadOnlyThreeTriosModel model;
  protected int highlightRow;
  protected ThreeTriosPlayerActions playerListener;
  protected boolean gameEnd;

  /**
   * Constructor for AbstractThreeTriosHand.
   * @param model model of game for whose Red and Blue player's hands are to be
   *              represented.
   */
  public AbstractThreeTriosHand(ReadOnlyThreeTriosModel model) {
    this.model = model;
    this.setPreferredSize(new Dimension(100, model.numRows() * 100));
    highlightRow = -1;
    this.gameEnd = false;
  }

  @Override
  protected void paintComponent(Graphics g) {
    Graphics2D g2d = (Graphics2D)g.create();
    g2d.transform(getLogicalToPhysicalXForm());
    this.drawBoard(g2d);
  }

  /**
   * Draws all of the cards in the hand.
   * @param g2d the graphics object used to draw.
   */
  protected abstract void drawBoard(Graphics2D g2d);

  @Override
  public void refresh() {
    this.repaint();
  }

  @Override
  public void addPlayerListener(ThreeTriosPlayerActions playerListener) {
    this.playerListener = playerListener;
  }

  @Override
  public void gameEnd() {
    this.gameEnd = true;
  }

  /**
   * Creates a transform that can scale logical dimensions of the player hand into the model
   * dimensions, which are determined by the number of cards in the players hand.
   * @return a scaled AffineTransform
   */
  protected abstract AffineTransform getLogicalToModel();

  // logical coordinates for hand size x 1 have width 50, height 250
  // physical coordinates for hand size x 1 have width 100, height 500
  /**
   * Computes the logical dimensions for the hand, dependent on the number of cards that the
   * relevant player has in hand.
   * @return a Dimension representing the logical dimensions of the hand.
   */
  protected Dimension getLogicalDimensions() {
    return new Dimension(50, this.model.numRows() * 50);
  }

  /**
   * Creates a transform that can scale physical dimensions of the panel into logical dimensions
   * of the player hand.
   * @return a scaled AffineTransform
   */
  protected AffineTransform getPhysicalToLogical() {
    AffineTransform xform = new AffineTransform();
    Dimension logicalDims = getLogicalDimensions();
    xform.scale(logicalDims.getWidth() / this.getWidth(),
            logicalDims.getHeight() / this.getHeight());
    return xform;
  }

  /**
   * Creates a transform that can scale logical dimensions of the player hand into physical
   * dimensions of the panel.
   * @return a scaled AffineTransform
   */
  protected AffineTransform getLogicalToPhysicalXForm() {
    AffineTransform xform = new AffineTransform();
    Dimension logicalDims = getLogicalDimensions();
    xform.scale(this.getWidth() / logicalDims.getWidth(),
            this.getHeight() / logicalDims.getHeight());
    return xform;
  }

  @Override
  public abstract void toggleHighlight(int clickedRow);

  @Override
  public abstract void unhighlight();

  /**
   * MouseListener to allow client to click cards in the hand.
   */
  protected abstract static class HandClickListener implements MouseListener {

    @Override
    public void mouseClicked(MouseEvent e) {
      // this is going to get overridden in the subclasses.
    }

    @Override
    public void mousePressed(MouseEvent e) {
      // this class does not need to handle when a mouse is pressed
    }

    @Override
    public void mouseReleased(MouseEvent e) {
      // this class does not need to handle when a mouse is released
    }

    @Override
    public void mouseEntered(MouseEvent e) {
      // this class does not need to handle when a mouse enters the window
    }

    @Override
    public void mouseExited(MouseEvent e) {
      // this class does not need to handle when a mouse exits the window
    }
  }
}

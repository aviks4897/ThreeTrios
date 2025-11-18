package cs3500.threetrios.provider.view;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.util.List;

import javax.swing.*;

import cs3500.threetrios.provider.model.Card;
import cs3500.threetrios.provider.model.Cell;
import cs3500.threetrios.provider.model.PlayerColor;
import cs3500.threetrios.provider.model.ReadOnlyThreeTriosModel;
import cs3500.threetrios.provider.player.ThreeTriosPlayerActions;
import cs3500.threetrios.provider.view.CardView;

/**
 * Displays the current board for a game of ThreeTrios. Displays the current gamestate,
 * and shows cards that have been played, hole cells are represented as gray, and playable
 * cells are represented as white.
 */
public class ThreeTriosGameBoard extends JPanel implements ThreeTriosBoard {

  private ReadOnlyThreeTriosModel model;

  private ThreeTriosPlayerActions playerListener;
  private boolean gameEnd;

  /**
   * Constructor for ThreeTriosGameBoard.
   * @param model the model whose grid is to be displaued.
   */
  public ThreeTriosGameBoard(ReadOnlyThreeTriosModel model) {
    this.model = model;
    this.setPreferredSize(new Dimension(model.numCols() * 100, model.numRows() * 100));
    this.addMouseListener(new BoardClickListener());
    this.gameEnd = false;
  }

  @Override
  protected void paintComponent(Graphics g) {
    Graphics2D g2d = (Graphics2D)g.create();
    g2d.transform(getLogicalToPhysicalXForm());
    this.drawBoard(g2d);
  }

  private void drawBoard(Graphics2D g2d) {
    List<Cell> grid = this.model.grid();
    // draw rows then columns
    for (int row = 0; row < this.model.numRows(); row++) {
      for (int col = 0; col < this.model.numCols(); col++) {
        this.drawCell(g2d, grid.get(row * this.model.numCols() + col),
                row * 50, col * 50);
      }
    }
  }

  /**
   * Draws each cell, and displays if it is empty, a hole cell, or has a card.
   * @param g2d Graphics object that is drawing the cell.
   * @param cell the cell to be drawn.
   * @param top top coordinate of the cell.
   * @param left left coordinate of the cell.
   */
  private void drawCell(Graphics2D g2d, Cell cell, int top, int left) {
    if (cell.isCardCell() && cell.isEmpty()) {
      g2d.setColor(Color.WHITE);
      CellView cellView = new CellView(top, left, 50);
      g2d.fill(cellView);
      g2d.setColor(Color.BLACK);
      g2d.draw(cellView);
    }
    else if (cell.isCardCell() && !cell.isEmpty()) {
      CardView cardView = new CardView(top, left, 50, 50);
      if (cell.card().color().equals(PlayerColor.Red)) {
        g2d.setColor(new Color(255, 153, 204));
      }
      else {
        g2d.setColor(new Color(153, 204, 255));
      }
      g2d.fill(cardView);
      g2d.setColor(Color.BLACK);
      g2d.draw(cardView);
      Font font = new Font("Arial", Font.PLAIN, 10);
      g2d.setFont(font);

      cardView.drawValues(g2d, cell.card());
    }
    else {
      g2d.setColor(Color.GRAY);
      CellView cellView = new CellView(top, left, 50);
      g2d.fill(cellView);
      g2d.setColor(Color.BLACK);
      g2d.draw(cellView);
    }
  }

  // logical coordinates for 5x7 have width 350, height 250
  // physical coordinates for 5x7 have width 700, height 500

  /**
   * Computes the logical dimensions for the view, dependent on the number of rows and columns
   * that the game board has.
   * @return a Dimension representing the logical dimensions of the game board.
   */
  private Dimension getLogicalDimensions() {
    return new Dimension(this.model.numCols() * 50, this.model.numRows() * 50);
  }

  /**
   * Creates a transform that can scale logical dimensions of the game board into physical
   * dimensions of the panel.
   * @return a scaled AffineTransform
   */
  private AffineTransform getLogicalToPhysicalXForm() {
    AffineTransform xform = new AffineTransform();
    Dimension logicalDims = getLogicalDimensions();
    xform.scale(this.getWidth() / logicalDims.getWidth(),
            this.getHeight() / logicalDims.getHeight());
    return xform;
  }

  /**
   * Creates a transform that can scale physical dimensions of the panel into logical dimensions
   * of the game board.
   * @return a scaled AffineTransform
   */
  private AffineTransform getPhysicalToLogical() {
    AffineTransform xform = new AffineTransform();
    Dimension logicalDims = getLogicalDimensions();
    xform.scale(logicalDims.getWidth() / this.getWidth(),
            logicalDims.getHeight() / this.getHeight());
    return xform;
  }

  /**
   * Creates a transform that can scale logical dimensions of the game board into the model
   * dimensions, which are determined by the number of rows and columns in the model's grid.
   * @return a scaled AffineTransform
   */
  private AffineTransform getLogicalToModel() {
    List<Card> hand = this.model.playerHand(PlayerColor.Blue);
    AffineTransform xform = new AffineTransform();
    Dimension logicalDims = getLogicalDimensions();
    xform.scale(this.model.numCols() / logicalDims.getWidth(),
            this.model.numRows() / logicalDims.getHeight());
    return xform;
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
   * MouseListener to allow client to click cells on the board.
   */
  private class BoardClickListener implements MouseListener {

    @Override
    public void mouseClicked(MouseEvent e) {
      if (playerListener.canClick() && !gameEnd && playerListener.currentTurn()) {
        AffineTransform physicalToLogical = getPhysicalToLogical();
        AffineTransform logicalToModel = getLogicalToModel();

        Point2D evtPt = e.getPoint();
        Point2D pt = physicalToLogical.transform(evtPt, null);
        logicalToModel.transform(pt, pt);
        playerListener.selectCell((int) pt.getY(), (int) pt.getX());
      }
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

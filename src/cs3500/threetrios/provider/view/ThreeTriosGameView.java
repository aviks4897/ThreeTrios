package cs3500.threetrios.provider.view;

import javax.swing.*;

import cs3500.threetrios.provider.model.ReadOnlyThreeTriosModel;
import cs3500.threetrios.provider.player.ThreeTriosPlayerActions;
import cs3500.threetrios.provider.view.ThreeTriosBlueHand;
import cs3500.threetrios.provider.view.ThreeTriosGameBoard;

/**
 * Displays a game of ThreeTrios. Shows the current game board, the Red player's hand,
 * and the Blue player's hand.
 */
public class ThreeTriosGameView extends JFrame implements ThreeTriosView {

  private final ThreeTriosGameBoard boardPanel;
  private final ThreeTriosRedHand redHand;
  private final ThreeTriosBlueHand blueHand;

  /**
   * Constructor for ThreeTriosGameView. Displays the game state of the ReadOnly model
   * that is passed in.
   * @param model the model to be displayed.
   */
  public ThreeTriosGameView(ReadOnlyThreeTriosModel model) {
    this.boardPanel = new ThreeTriosGameBoard(model);
    this.redHand = new ThreeTriosRedHand(model);
    this.blueHand = new ThreeTriosBlueHand(model);

    this.setSize((model.numCols() + 2) * 100, model.numRows() * 100);
    this.setTitle("Current player: " + model.currPlayer().toString());
    this.setDefaultCloseOperation(EXIT_ON_CLOSE);

    GroupLayout layout = new GroupLayout(getContentPane());
    getContentPane().setLayout(layout);

    layout.setHorizontalGroup(layout.createSequentialGroup()
            .addComponent(redHand)
            .addComponent(boardPanel)
            .addComponent(blueHand));
    layout.setVerticalGroup(layout.createParallelGroup()
            .addComponent(redHand)
            .addComponent(boardPanel)
            .addComponent(blueHand));
    this.pack();
  }

  @Override
  public void refresh() {
    this.repaint();
  }

  @Override
  public void makeVisible() {
    this.setVisible(true);
  }

  @Override
  public void setPlayerListener(ThreeTriosPlayerActions playerListener) {
    this.redHand.addPlayerListener(playerListener);
    this.boardPanel.addPlayerListener(playerListener);
    this.blueHand.addPlayerListener(playerListener);
    this.setTitle(playerListener.color().toString());
    this.refresh();
  }

  @Override
  public void showMessage(String message) {
    JOptionPane.showMessageDialog(this, message);
  }

  @Override
  public void gameEnd() {
    this.redHand.gameEnd();
    this.boardPanel.gameEnd();
    this.blueHand.gameEnd();
  }

  @Override
  public void unhighlight() {
    this.redHand.unhighlight();
    this.blueHand.unhighlight();
  }
}


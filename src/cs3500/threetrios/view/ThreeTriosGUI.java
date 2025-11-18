package cs3500.threetrios.view;


import cs3500.threetrios.Player;
import cs3500.threetrios.model.PlayerColor;
import cs3500.threetrios.model.ReadOnlyTTGModel;
import cs3500.threetrios.model.Card;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 * ThreeTriosGUI view that is a subclass of JFrame
 * and creates the window that shows the game.
 * It utilizes both HandPanels and the GridPanel
 * to create the layout in the proper format.
 */
public class ThreeTriosGUI extends JFrame implements IView {
  private HandPanel redPanel;
  private HandPanel bluePanel;
  private GridPanel gridPanel;
  private final ReadOnlyTTGModel<?> model;


  /**
   * ThreeTriosGUI constructor that creates window displaying state of game.
   *
   * @param model is a ReadOnlyModel that is used to get only the non-mutable values
   *              necessary for the game.
   */
  public <C extends Card> ThreeTriosGUI(ReadOnlyTTGModel<C> model) {
    this.model = model;
    this.setLayout(new BorderLayout());
    this.setSize(500, 500);
    redPanel = new HandPanel(Color.RED, this.model.getHand(PlayerColor.Red));
    bluePanel = new HandPanel(Color.BLUE, this.model.getHand(PlayerColor.Blue));
    gridPanel = new GridPanel(this.model.getCopyOfGrid(), redPanel, bluePanel);
    this.setTitle("Current Player: " + model.getTurn().toString());
    this.add(BorderLayout.WEST, redPanel);
    this.add(BorderLayout.EAST, bluePanel);
    this.add(BorderLayout.CENTER, gridPanel);
  }

  @Override
  public void refreshPanels(Features features) {
    this.remove(redPanel);
    this.remove(bluePanel);
    this.remove(gridPanel);
    redPanel = new HandPanel(Color.RED, model.getHand(PlayerColor.Red));
    redPanel.addFeatures(features);
    bluePanel = new HandPanel(Color.BLUE, model.getHand(PlayerColor.Blue));
    bluePanel.addFeatures(features);
    gridPanel = new GridPanel(model.getCopyOfGrid(), redPanel, bluePanel);
    gridPanel.addFeatures(features);
    this.add(BorderLayout.WEST, redPanel);
    this.add(BorderLayout.EAST, bluePanel);
    this.add(BorderLayout.CENTER, gridPanel);
    this.setTitle("Current Player: " + model.getTurn().toString());
    this.revalidate();
    this.repaint();
    display((true));
  }

  @Override
  public void disableAllButtonsBasedOnPlayer(Player color) {
    if (color.getPlayerColor() == PlayerColor.Red) {
      for (Component component : bluePanel.getComponents()) {
        if (component instanceof JPanel) {
          for (Component comp : ((JPanel) component).getComponents()) {
            if (comp instanceof JButton) {
              comp.setEnabled(false);
            }
          }
        }

      }
    } else {
      for (Component component : redPanel.getComponents()) {
        if (component instanceof JPanel) {
          for (Component comp : ((JPanel) component).getComponents()) {
            if (comp instanceof JButton) {
              comp.setEnabled(false);
            }
          }
        }
      }

    }
  }

  @Override
  public void enableAllButtons(Player color) {
    if (color.getPlayerColor() == PlayerColor.Red) {
      for (Component component : redPanel.getComponents()) {
        if (component instanceof JPanel) {
          for (Component comp : ((JPanel) component).getComponents()) {
            if (comp instanceof JButton) {
              comp.setEnabled(true);
            }
          }
        }
      }
    } else {
      for (Component component : bluePanel.getComponents()) {
        if (component instanceof JPanel) {
          for (Component comp : ((JPanel) component).getComponents()) {
            if (comp instanceof JButton) {
              comp.setEnabled(true);
            }
          }
        }
      }
    }
  }


  @Override
  public void addFeatures(Features features) {
    this.redPanel.addFeatures(features);
    this.bluePanel.addFeatures(features);
    this.gridPanel.addFeatures(features);
  }

  @Override
  public void display(boolean show) {
    this.setVisible(show);
  }


}

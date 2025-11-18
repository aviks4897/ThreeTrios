package cs3500.threetrios.view;

import cs3500.threetrios.model.Card;
import cs3500.threetrios.model.Cells;
import cs3500.threetrios.model.GridCells;
import cs3500.threetrios.model.Pair;
import cs3500.threetrios.model.SimpleCard;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * GridPanel is a subclass of JPanel and implements FeatureListener
 * to construct a representation of the grid board visually.
 * GridPanel consists of subPanels that initially start off as
 * yellow or gray, representing a hole or an unfilled cell. These
 * change as cards are played on them, which is facilitated by using
 * two handpanel classes.
 */
public class GridPanel extends JPanel {

  private final HandPanel redPanel;
  private final HandPanel bluePanel;

  private final List<Features> featuresList = new ArrayList<>();

  private final int cols;

  /**
   * GridPanel constructor.
   *
   * @param grid      is the representation used in the model.
   * @param redPanel  is Player red's hand view.
   * @param bluePanel is Player blue's hand view.
   */
  public GridPanel(GridCells[][] grid, HandPanel redPanel, HandPanel bluePanel) {

    this.redPanel = redPanel;
    this.bluePanel = bluePanel;
    this.setLayout(new GridLayout(grid.length, grid[0].length, 1, 1));

    cols = grid[0].length;

    for (GridCells[] gridCells : grid) {
      for (int j = 0; j < cols; j++) {
        JPanel cellPanel = new JPanel();
        JButton button = new JButton();
        if (gridCells[j].getCell() == Cells.Block) {
          cellPanel.setBackground(Color.DARK_GRAY);
        } else if (gridCells[j].getCell() == Cells.Unfilled) {
          cellPanel.setBackground(Color.YELLOW);
          cellPanel.add(clickButton(cellPanel, button));
        } else {
          SimpleCard card = gridCells[j].getCard();
          cellPanel = createCard(card, card.getColor());
        }


        button.setBackground(cellPanel.getBackground());
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);


        this.add(cellPanel);


      }
    }


  }

  private JPanel createCard(Card card, Color color) {
    JPanel panel = new JPanel(new BorderLayout());
    SimpleCard simpleCard = (SimpleCard) card;
    String north = checkA(simpleCard.getNorth());
    String south = checkA(simpleCard.getSouth());
    String east = checkA(simpleCard.getEast());
    String west = checkA(simpleCard.getWest());
    JLabel northLabel = new JLabel(north, SwingConstants.CENTER);
    JLabel southLabel = new JLabel(south, SwingConstants.CENTER);
    JLabel eastLabel = new JLabel(east, SwingConstants.CENTER);
    JLabel westLabel = new JLabel(west, SwingConstants.CENTER);
    panel.add(northLabel, BorderLayout.NORTH);
    panel.add(southLabel, BorderLayout.SOUTH);
    panel.add(eastLabel, BorderLayout.EAST);
    panel.add(westLabel, BorderLayout.WEST);
    panel.setBackground(color);
    panel.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.GRAY));


    return panel;
  }

  private String checkA(int dir) {
    if (dir == 10) {
      return "A";
    } else {
      return Integer.toString(dir);
    }
  }

  private JButton clickButton(JPanel panel, JButton button) {
    button.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
        int row = highlight(panel).getFirst();
        int col = highlight(panel).getSecond();
        System.out.println("(" + row + "," + col + ")");
        if (redPanel.isPanelClicked() && redPanel.getHighlightedPanel() != null) {
          redPanel.getHighlightedPanel().setBorder(null);
          removeAndAddPanel(redPanel, panel);
          panel.remove(button);
          redPanel.setHighlightedPanel();
          for (Features features : featuresList) {
            features.placeCard(row, col);
          }
        } else if (bluePanel.isPanelClicked() && bluePanel.getHighlightedPanel() != null) {
          bluePanel.getHighlightedPanel().setBorder(null);
          removeAndAddPanel(bluePanel, panel);
          panel.remove(button);
          bluePanel.setHighlightedPanel();
          for (Features features : featuresList) {
            features.placeCard(row, col);
          }

        }


      }

    });

    return button;
  }

  private void removeAndAddPanel(HandPanel hand, JPanel panel) {
    int index = highlightedGridPanelIdx(panel);
    JPanel panelToAdd = hand.getHighlightedPanel();
    hand.remove(panelToAdd);
    this.remove(panel);
    this.add(panelToAdd, index);
    this.revalidate();
    this.repaint();
  }


  private int highlightedGridPanelIdx(JPanel panel) {
    Component[] components = this.getComponents();
    for (int i = 0; i < components.length; i++) {
      if (components[i] == panel) {
        return i;
      }
    }
    return -1;
  }

  private Pair highlight(JPanel panel) {
    Component[] components = this.getComponents();
    int col = 0;
    int row = 0;
    for (int i = 0; i < components.length; i++) {
      if (components[i] == panel) {
        col = i % cols;
        row = i / cols;
      }
    }

    return new Pair(row, col);
  }


  /**
   * Adds features to panel.
   *
   * @param features is the listener.
   */
  public void addFeatures(Features features) {
    this.featuresList.add(features);
  }


}

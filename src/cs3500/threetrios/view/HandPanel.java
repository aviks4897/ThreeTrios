package cs3500.threetrios.view;

import cs3500.threetrios.model.Card;
import cs3500.threetrios.model.SimpleCard;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

/**
 * HandPanel is a subclass of JPanel and provides
 * a visual representation of each Player's hand. Each
 * panel consists of stacked sub-panels that each hold a button
 * to highlight it.
 */
public class HandPanel extends JPanel {
  private JPanel highlightedPanel = null;
  private JButton placeButton;

  private final List<Features> featuresListeners = new ArrayList<>();


  /**
   * HandPanel constructor that sets size of each handpanel and
   * creates it as a vertical BoxLayout.
   *
   * @param color specifies color of each hand.
   * @param hand  specifies the hand of cards.
   */
  public <C extends Card> HandPanel(Color color, List<C> hand) {
    this.setMinimumSize(new Dimension(200, 0));
    this.setMaximumSize(new Dimension(200, 500));
    this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

    for (C card : hand) {
      this.add(createCard(card, color));
    }

  }


  private String checkA(int dir) {
    if (dir == 10) {
      return "A";
    } else {
      return Integer.toString(dir);
    }

  }

  private void handleButtonClick(JPanel panel) {
    if (highlightedPanel == panel) {
      panel.setBorder(null);
      highlightedPanel = null;
    } else {
      if (highlightedPanel != null) {
        highlightedPanel.setBorder(null);
      }
      panel.setBorder(new LineBorder(Color.BLACK, 5));
      highlightedPanel = panel;
    }
    int handIdx = highlightedHandPanel(panel);
    System.out.println("Player " + colorToString(panel.getBackground()) + " at index " +
        handIdx);
    for (Features features : featuresListeners) {
      features.setIndex(handIdx);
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
    JButton button = new JButton();
    button.setBackground(color);
    button.setOpaque(true);
    button.setBorderPainted(false);
    button.setFocusPainted(false);
    button.addActionListener(e -> handleButtonClick(panel));
    panel.add(northLabel, BorderLayout.NORTH);
    panel.add(southLabel, BorderLayout.SOUTH);
    panel.add(eastLabel, BorderLayout.EAST);
    panel.add(westLabel, BorderLayout.WEST);
    panel.add(button);
    panel.setBackground(color);
    panel.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.GRAY));


    return panel;
  }

  /**
   * Adding listener to panel.
   *
   * @param features is the feature that needs to be connected.
   */
  public void addFeatures(Features features) {
    this.featuresListeners.add(features);
  }


  private String colorToString(Color color) {
    if (color.equals(Color.RED)) {
      return "Red";
    } else {
      return "Blue";
    }
  }

  private int highlightedHandPanel(JPanel panel) {
    Component[] components = this.getComponents();
    for (int i = 0; i < components.length; i++) {
      if (components[i] == panel) {
        return i;
      }
    }
    return -1;
  }

  /**
   * This returns the highlightedPanel.
   */
  public JPanel getHighlightedPanel() {
    return highlightedPanel;
  }

  /**
   * This returns if a certain panel is clicked.
   */
  public boolean isPanelClicked() {
    return highlightedPanel != null;
  }

  /**
   * This will set the highlighted panel.
   */
  public void setHighlightedPanel() {
    this.highlightedPanel = null;
  }
}
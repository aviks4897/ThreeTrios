package cs3500.threetrios.view;

import cs3500.threetrios.Player;

/**
 * IView interface that constructs
 * all methods that the GUI should care about
 * and pass on to the controller to follow
 * the Observer pattern.
 */
public interface IView {

  /**
   * Adds the controller feature to the view
   * to successfully tie the two together.
   * Adds features for all components,
   * including gridPanel and HandPanel.
   *
   * @param features is the feature, or controller, tied to the view.
   */
  void addFeatures(Features features);

  /**
   * Refreshes panel components in the
   * frame to reflect current state of model
   * and game.
   *
   * @param features is re-added after every refresh because
   *                 old panels are removed, and thus so is the feature.
   */
  void refreshPanels(Features features);

  /**
   * Displays the view.
   *
   * @param show boolean sets whether the view should be displayed or not.
   */
  void display(boolean show);

  /**
   * Disables all buttons in opposite players panel.
   *
   * @param color is the player whose buttons remain enabled.
   */
  void disableAllButtonsBasedOnPlayer(Player color);

  /**
   * Enables all buttons in given player's panel.
   *
   * @param color is the player whose buttons are enabled.
   */
  void enableAllButtons(Player color);

}

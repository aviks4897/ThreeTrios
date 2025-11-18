package cs3500.threetrios.model;

import cs3500.threetrios.view.Features;

/**
 * Interface for model features that
 * outlines necessary methods for connecting
 * the controller and the view with the state
 * of the model.
 */
public interface ModelFeatures {

  /**
   * Adds controller as a listener and places itself
   * in the observer patter.
   *
   * @param features is the feature connecting the model.
   */
  void addListeners(Features features);

  /**
   * Refreshes view with current state
   * of game.
   */
  void refreshView();

  /**
   * Displays turn before each move.
   */
  void displayTurn();
}

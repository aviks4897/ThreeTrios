package cs3500.threetrios.controller;

import cs3500.threetrios.MachinePlayer;
import cs3500.threetrios.Player;
import cs3500.threetrios.model.Coord;
import cs3500.threetrios.model.PlayerColor;
import cs3500.threetrios.model.PlayerType;
import cs3500.threetrios.model.SimpleCard;
import cs3500.threetrios.model.Strategy;
import cs3500.threetrios.model.TTGModel;
import cs3500.threetrios.view.Features;
import cs3500.threetrios.view.IView;

import java.io.FileNotFoundException;

import javax.swing.JOptionPane;

/**
 * TTG Controller class that runs through the game
 * while acting as a listener for both the model and
 * the view, thus following the Observer pattern.
 */
public class TTGController implements Features {

  private TTGModel<SimpleCard> model;

  private final IView view;

  private final Player player;

  private int handIdx;


  /**
   * Constructor that initializes
   * the view, model, and player.
   * Disables all buttons of the opposite
   * player.
   *
   * @param model  is the ThreeTrios model.
   * @param view   is the GUI needed for the game.
   * @param player is the player that is playing.
   */
  public TTGController(TTGModel<SimpleCard> model, IView view, Player player) {
    this.model = model;
    this.view = view;
    this.view.addFeatures(this);
    this.player = player;
    this.handIdx = -1;
    this.model.addListeners(this);

  }

  /**
   * Displaying the view.
   */
  public void goPlay() {

    this.view.disableAllButtonsBasedOnPlayer(player);
    view.display(true);
  }


  @Override
  public void placeCard(int row, int col) {
    try {
      if (model.getTurn().equals(player.getPlayerColor())) {
        view.enableAllButtons(player);
        if (handIdx > -1) {
          System.out.println("Placing card at row " + row + " and col " + col +
              ", Hand index: " + handIdx);
          model.placeCard(row, col, handIdx);
        } else {
          JOptionPane.showMessageDialog(null, "Hand index is not set.");
          model.refreshView();
        }
      } else {
        view.disableAllButtonsBasedOnPlayer(player);
        JOptionPane.showMessageDialog(null, "It is not your turn.");
        model.refreshView();
      }
    } catch (FileNotFoundException e) {
      JOptionPane.showMessageDialog(null, e.getMessage());
      model.refreshView();
    }
    if (model.isGameOver()) {
      PlayerColor playerColor = model.gameWinner();
      JOptionPane.showMessageDialog(null, "Game Over: " + model.gameWinner() + " - Score:" +
          model.getPlayerScore(playerColor));
      model.refreshView();
    }
  }

  @Override
  public void setIndex(int handIdx) {
    view.disableAllButtonsBasedOnPlayer(player);
    this.handIdx = handIdx;
  }

  @Override
  public void machinePlay() {
    if (player.getPlayerType().equals(PlayerType.Machine) &&
        model.getTurn().equals(player.getPlayerColor())) {
      if (!model.isGameOver()) {
        MachinePlayer machine = (MachinePlayer) player;
        Strategy strategy = machine.getStrategy();
        Coord playToCoord = strategy.chooseMove(model, player.getPlayerColor());
        this.handIdx = playToCoord.getHandIdx();
        placeCard(playToCoord.getRow(), playToCoord.getCol());
        refresh();
      } else {
        PlayerColor playerColor = model.gameWinner();
        JOptionPane.showMessageDialog(null, "Game Over: " + model.gameWinner() + " - Score:" +
            model.getPlayerScore(playerColor));
        model.refreshView();
      }
    }
  }

  @Override
  public void refresh() {
    view.disableAllButtonsBasedOnPlayer(player);
    view.refreshPanels(this);
  }

  @Override
  public void displayTurn(boolean turn) {
    PlayerColor color;
    if (turn) {
      color = PlayerColor.Blue;
    } else {
      color = PlayerColor.Red;
    }

    if (color == player.getPlayerColor()) {
      JOptionPane.showMessageDialog(null, "Player "
          + color +
          ": It is your turn");
    }

  }

}


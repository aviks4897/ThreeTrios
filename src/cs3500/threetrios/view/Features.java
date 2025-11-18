package cs3500.threetrios.view;


/**
 * Actions from the view features that are needed to
 * implement the button features of the game.
 */
public interface Features {

  /**
   * placeCard places the card in the model
   * after getting the specific
   * row and column cell to be placed from the gridPanel.
   * It then refreshes the view with the updated state
   * of the model.
   * @param row is the row the cell is at.
   * @param col is the column the cell is at.
   */
  void placeCard(int row, int col);

  /**
   * Sets the hand index of the card being placed.
   * Acts as a listener for buttons in handPanel.
   * @param handIdx is initalized to the field in
   *                the controller.
   */
  void setIndex(int handIdx);

  /**
   * Uses specified strategy of machine player
   * to get row and column that machine would play
   * and then calls placeCard.
   */
  void machinePlay();

  /**
   * Refreshes view with updated state of model
   * and re-adds the feature associated with it.
   */
  void refresh();

  void displayTurn(boolean turn);



}

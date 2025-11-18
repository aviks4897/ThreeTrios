package cs3500.threetrios.provider.model;

import java.util.List;

import cs3500.threetrios.model.Card;
import cs3500.threetrios.model.PlayerColor;

/**
 * A player in the ThreeTriosGame. Refer to PlayerInterfaceDesign.txt for more details on the
 * player interface.
 */
public interface Player {
  /**
   * Returns which color this player is.
   * @return string representation of player color.
   */
  String toString();

  /**
   * Returns the player's hand of cards.
   * Modifying the returned list should have no effect on player hand.
   * @return list of cards in this player's hand.
   */
  List<Card> hand();

  /**
   * Add given cards to the hand of this player and assign all cards to this player's color.
   * Only used to initialize the empty hand.
   * @param hand list of cards to add to hand.
   */
  void addCards(List<Card> hand);

  /**
   * Returns this player's color.
   * @return player's color.
   */
  PlayerColor color();

  /**
   * Determines the card that belongs at the given index in this player's hand.
   * @param cardIdx the index of the card to return.
   * @return the card at the given index.
   * @throws IllegalArgumentException if cardIdx is negative or greater than the number
   *         of cards in the hand.
   */
  Card getCardInHand(int cardIdx);

  /**
   * Plays the card at the given index, removing it from this player's hand.
   * @param cardIdx the 0-based index of the card to remove.
   */
  void playCard(int cardIdx);

  /**
   * Returns the given card to the given index of this player's hand.
   * @param cardToPlay the card to add back to the hand.
   * @param cardIdx the index to return the given hand to.
   */
  void returnToHand(Card cardToPlay, int cardIdx);
}

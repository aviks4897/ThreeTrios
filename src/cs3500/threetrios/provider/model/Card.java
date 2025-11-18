package cs3500.threetrios.provider.model;

import cs3500.threetrios.provider.model.PlayerColor;

/**
 * Represents a Card in the ThreeTrios game. A card is represented by the color of the player
 * who owns the card, the name of the card, and 4 AttackValues.
 */
public interface Card {
  /**
   * A string representation of the card, which consists of the name of the card followed
   * by the four attack values. The attack values are ordered by north, south, east, then west.
   * @return the string representation of the card.
   */
  String toString();

  /**
   * The cs3500.threetrios.model.Color enum value of the player that currently owns the card.
   * This can change based on battles.
   * @return the color value of the card.
   */
  PlayerColor color();

  /**
   * Updates the color associated with this card to the new color.
   * @param newColor the new color to be associated with this card.
   */
  void updateColor(PlayerColor newColor);

  /**
   * Uses the hash code of the card's name.
   * @return a unique hash code for this card.
   */
  int hashCode();

  /**
   * Returns a string representation of the card's color.
   * @return either 'R' or 'B' representing the card's color.
   * @throws IllegalArgumentException if color is not yet assigned.
   */
  String toColorString();

  /**
   * Battle with the card above this card. If this card wins, assigns the color of this card
   * to the defeated card.
   * @param topCard the card above this card.
   * @return whether this card beats the card above in battle.
   */
  boolean battleAbove(Card topCard);

  /**
   * Battle with the card below this card. If this card wins, assigns the color of this card
   * to the defeated card.
   * @param botCard the card below this card.
   * @return whether this card beats the card below in battle.
   */
  boolean battleBelow(Card botCard);

  /**
   * Battle with the card to the left of this card. If this card wins, assigns the color of this
   * card to the defeated card.
   * @param leftCard the card to the left of this card.
   * @return whether this card beats the card to the left of it in battle.
   */
  boolean battleLeft(Card leftCard);

  /**
   * Battle with the card to the right of this card. If this card wins, assigns the color of this
   * card to the defeated card.
   * @param rightCard the card to the right  this card.
   * @return whether this card beats the card to the right of it in battle.
   */
  boolean battleRight(Card rightCard);

  /**
   * Returns the north AttackValue of this card.
   * @return the north AttackValue.
   */
  AttackValue north();

  /**
   * Returns the south AttackValue of this card.
   * @return the south AttackValue.
   */
  AttackValue south();

  /**
   * Returns the east AttackValue of this card.
   * @return the east AttackValue.
   */
  AttackValue east();

  /**
   * Returns the west AttackValue of this card.
   * @return the west AttackValue.
   */
  AttackValue west();

  /**
   * Returns the name of the card.
   * @return the name of the card.
   */
  String name();
}

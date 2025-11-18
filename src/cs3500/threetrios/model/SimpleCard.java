package cs3500.threetrios.model;

import java.awt.Color;

/**
 * This represents each of the individual cards in the TTG game
 * which is implemented from the Card interface.
 */
public class SimpleCard implements Card {
  private final int north;
  private final int south;
  private final int west;
  private final int east;
  private final String cardName;
  private PlayerColor playerColor;

  /**
   * This represents the constructor for the simple card.
   */
  public SimpleCard(String cardName, String north, String south, String east, String west) {
    this.cardName = cardName;

    this.north = checkA(north);
    this.south = checkA(south);
    this.east = checkA(east);
    this.west = checkA(west);
  }

  /**
   * Copy SimpleCard constructor.
   */
  public SimpleCard(SimpleCard other) {
    this.north = other.north;
    this.south = other.south;
    this.east = other.east;
    this.west = other.west;
    this.cardName = other.cardName;
    this.playerColor = other.playerColor;
  }

  private int checkA(String e) {
    if (e.equalsIgnoreCase("A")) {
      return 10;
    } else {
      int num;
      try {
        num = Integer.parseInt(e);
      } catch (NumberFormatException ex) {
        throw new IllegalArgumentException("Not a number");
      }

      return num;
    }
  }

  /**
   * This represents the getter method for the north private field.
   */
  public int getNorth() {
    return north;
  }

  /**
   * This represents the getter method for the south private field.
   */
  public int getSouth() {
    return south;
  }

  /**
   * This represents the getter method for the west private field.
   */
  public int getWest() {
    return west;
  }

  /**
   * This represents the getter method for the east private field.
   */
  public int getEast() {
    return east;
  }

  @Override
  public String toString() {
    return cardName + " " + north + " " + south + " " + east + " " + west;
  }

  /**
   * This is the setter method for the player private field.
   */
  public void setPlayer(PlayerColor playerColor) {
    this.playerColor = playerColor;
  }

  /**
   * This is the getter method for the player private field.
   */
  public PlayerColor getPlayer() {
    return playerColor;
  }

  /**
   * This method represents the getter for the color.
   */
  public Color getColor() {
    if (playerColor == PlayerColor.Blue) {
      return Color.BLUE;
    } else {
      return Color.RED;
    }
  }

  public String getCardName() {
    return cardName;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) {
      return true;
    }


    if (obj == null || getClass() != obj.getClass()) {
      return false;
    }

    SimpleCard other = (SimpleCard) obj;

    return cardName.equals(other.cardName) && east == other.east && north == other.north
        && south == other.south && west == other.west;
  }

  @Override
  public int hashCode() {
    return 0;
  }
}

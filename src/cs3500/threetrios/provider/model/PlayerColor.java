package cs3500.threetrios.provider.model;

/**
 * An enum representing the two player colors, red and blue, that are available in the ThreeTrios
 * game.
 */
public enum PlayerColor {
  Red("r"),
  Blue("b");

  private final String color;

  /**
   * Returns the color associated with the enum.
   * @return color.
   */
  public String color() {
    return this.color;
  }

  @Override
  public String toString() {
    switch (this) {
      case Red: return "RED";
      case Blue: return "BLUE";
      default: throw new IllegalArgumentException("Must be red or blue");
    }
  }

  PlayerColor(String color) {
    this.color = color;
  }

  /**
   * Returns the opposite color from this.
   * @return The opposite player color.
   */
  public PlayerColor opposite() {
    switch (this) {
      case Red: return Blue;
      case Blue: return Red;
      default: throw new IllegalArgumentException("Must be red or blue");
    }
  }

}

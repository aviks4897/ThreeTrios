package cs3500.threetrios.provider.model;

/**
 * An enum representing the four attack values on a Card. Each AttackValue can be 1-10, with
 * 10 being represented by an A in the game.
 */
public enum AttackValue {
  One(1),
  Two(2),
  Three(3),
  Four(4),
  Five(5),
  Six(6),
  Seven(7),
  Eight(8),
  Nine(9),
  Ten(10);

  private final int attackValue;

  /**
   * Returns the attack value integer of this enum.
   * @return integer representing the attack value.
   */
  public int attackValue() {
    return this.attackValue;
  }

  /**
   * Converts integer value to an enum value.
   * @param num is the integer to convert.
   * @return the appropriate AttackValue.
   */
  public static AttackValue numToEnum(int num) {
    switch (num) {
      case 1:
        return One;
      case 2:
        return Two;
      case 3:
        return Three;
      case 4:
        return Four;
      case 5:
        return Five;
      case 6:
        return Six;
      case 7:
        return Seven;
      case 8:
        return Eight;
      case 9:
        return Nine;
      case 10:
        return Ten;
      default:
        throw new IllegalArgumentException("Must be 1-10");
    }
  }

  @Override
  public String toString() {
    switch (this) {
      case One:
      case Two:
      case Three:
      case Four:
      case Five:
      case Six:
      case Seven:
      case Eight:
      case Nine:
        return "" + this.attackValue;
      case Ten:
        return "A";
      default:
        throw new IllegalArgumentException("Must be 1-10");
    }
  }

  AttackValue(int attackValue) {
    this.attackValue = attackValue;
  }
}

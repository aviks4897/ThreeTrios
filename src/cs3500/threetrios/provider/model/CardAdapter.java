package cs3500.threetrios.provider.model;

import java.awt.*;

import cs3500.threetrios.model.SimpleCard;


public class CardAdapter implements Card {


  private SimpleCard card;

  public CardAdapter(SimpleCard card) {
    this.card = card;
  }

  @Override
  public PlayerColor color() {
    if (card.getColor().equals(Color.BLUE)){
      return PlayerColor.Blue;
    }
    return PlayerColor.Red;
  }

  @Override
  public void updateColor(cs3500.threetrios.provider.model.PlayerColor newColor) {

  }

  @Override
  public void updateColor(cs3500.threetrios.model.PlayerColor newColor) {

  }

  @Override
  public String toColorString() {

  }

  @Override
  public boolean battleAbove(Card topCard) {
    return false;
  }

  @Override
  public boolean battleBelow(Card botCard) {
    return false;
  }

  @Override
  public boolean battleLeft(Card leftCard) {
    return false;
  }

  @Override
  public boolean battleRight(Card rightCard) {
    return false;
  }

  @Override
  public AttackValue north() {
    return AttackValue.numToEnum(card.getNorth());
  }


  @Override
  public AttackValue south() {
    return AttackValue.numToEnum(card.getSouth());
  }

  @Override
  public AttackValue east() {
    return AttackValue.numToEnum(card.getEast());
  }

  @Override
  public AttackValue west() {
    return AttackValue.numToEnum(card.getWest());
  }

  @Override
  public String name() {
    return card.getCardName();
  }
}

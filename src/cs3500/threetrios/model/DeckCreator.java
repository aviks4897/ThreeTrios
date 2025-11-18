package cs3500.threetrios.model;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * This class reads the file to create the deck.
 */
public class DeckCreator {
  /**
   * This method builds the deck by scanning through it.
   */
  public List<SimpleCard> buildDeck(String fileName) throws FileNotFoundException {
    File file = new File(fileName);
    Scanner configSc = new Scanner(file);
    List<SimpleCard> deck = new ArrayList<>();
    while (configSc.hasNext()) {
      SimpleCard card = new SimpleCard(configSc.next(), configSc.next(),
          configSc.next(), configSc.next(), configSc.next());
      deck.add(card);
    }
    return deck;
  }
}

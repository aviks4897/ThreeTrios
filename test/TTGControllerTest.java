import cs3500.threetrios.model.SimpleCard;
import cs3500.threetrios.model.TTGModel;

import java.io.FileNotFoundException;

import org.junit.Assert;
import org.junit.Test;

/**
 * These are the tests for the controller.
 */
public class TTGControllerTest {
  @Test
  public void placeCardTest() throws FileNotFoundException {
    Appendable out = new StringBuilder();
    TTGModel<SimpleCard> model = new SoloTTGMockModel(out);
    model.placeCard(0, 0, 0);
    String expectedOutput = "Row: 0Col: 0";
    Assert.assertEquals(expectedOutput, out.toString());
  }

  @Test
  public void placingMultipleCardsTest() throws FileNotFoundException {
    Appendable out = new StringBuilder();
    TTGModel<SimpleCard> model = new SoloTTGMockModel(out);
    model.placeCard(0, 0, 0);
    model.placeCard(1, 0, 0);
    model.placeCard(1, 1, 0);
    String expectedOutput = "Row: 0Col: 0Row: 1Col: 0Row: 1Col: 1";
    Assert.assertEquals(expectedOutput, out.toString());
  }

  @Test
  public void testGetGridCells() throws FileNotFoundException {
    Appendable out = new StringBuilder();
    TTGModel<SimpleCard> model = new SoloTTGMockModel(out);
    model.startGame();
    model.getGridCell(0, 0);
    String expectedOutput = "Checking cell coordinate 00";
    Assert.assertEquals(expectedOutput, out.toString());
  }

  @Test
  public void testNotGameOver() throws FileNotFoundException {
    Appendable out = new StringBuilder();
    TTGModel<SimpleCard> model = new SoloTTGMockModel(out);
    model.startGame();
    model.getGridCell(0, 0);
    Assert.assertFalse(model.isGameOver());
  }

  @Test
  public void testGetMultipleGridCells() throws FileNotFoundException {
    Appendable out = new StringBuilder();
    TTGModel<SimpleCard> model = new SoloTTGMockModel(out);
    model.startGame();
    model.getGridCell(0, 0);
    model.getGridCell(2, 2);
    model.getGridCell(0, 2);
    String expectedOutput = "Checking cell coordinate 00 " +
        "Checking cell coordinate 22" +
        "Checking cell coordinate 02";
    Assert.assertEquals(expectedOutput, out.toString());
  }

  @Test
  public void testGridRow() throws FileNotFoundException {
    Appendable out = new StringBuilder();
    TTGModel<SimpleCard> model = new SoloTTGMockModel(out);
    model.startGame();
    Assert.assertEquals(3, model.getGridRowLength());
  }

  @Test
  public void testGridColumn() throws FileNotFoundException {
    Appendable out = new StringBuilder();
    TTGModel<SimpleCard> model = new SoloTTGMockModel(out);
    model.startGame();
    Assert.assertEquals(3, model.getGridColumnLength());
  }

  @Test(expected = IllegalArgumentException.class)
  public void invalidRowPlaceCardTest() throws FileNotFoundException {
    Appendable out = new StringBuilder();
    TTGModel<SimpleCard> model = new SoloTTGMockModel(out);
    model.placeCard(3, 0, 0);
  }

  @Test(expected = IllegalArgumentException.class)
  public void invalidColumnPlaceCardTest() throws FileNotFoundException {
    Appendable out = new StringBuilder();
    TTGModel<SimpleCard> model = new SoloTTGMockModel(out);
    model.placeCard(0, 3, 0);
  }

}

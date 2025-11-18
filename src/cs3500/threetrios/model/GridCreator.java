package cs3500.threetrios.model;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * This class creates the grid by scanning a file.
 */
public class GridCreator {

  /**
   * This is the method that creates a deck initializing the state
   * of the cells in the grid with whatever is read from the file.
   */
  public GridCells[][] buildGrid(String fileName) throws FileNotFoundException {
    File file = new File(fileName);
    Scanner configSc = new Scanner(file);
    int row = Integer.parseInt(configSc.next());
    int col = Integer.parseInt(configSc.next());
    GridCells[][] grid = new GridCells[row][col];
    for (int i = 0; i < grid.length; i++) {
      String rowData = configSc.next();
      for (int j = 0; j < grid[0].length; j++) {
        char c = rowData.charAt(j);
        if (c == 'C') {
          grid[i][j] = new GridCells(Cells.Unfilled);
        } else {
          grid[i][j] = new GridCells(Cells.Block);
        }
      }
    }
    return grid;
  }
}

package cs3500.threetrios.model;

/**
 * This class represents the state of the cells in the grid.
 * Block represents a hole, Unfilled are all potential cells
 * that could be played and Filled are cells on the board
 * with cards in them. Used to easily understand availability
 * in the game and what can be played where.
 * Also used to track when the game is over,
 * when all Cells that can be Filled
 * are Filled.
 */
public enum Cells {
  Block,
  Unfilled,
  Filled
}

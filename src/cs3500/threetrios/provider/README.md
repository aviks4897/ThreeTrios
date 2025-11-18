# Game Overview:
Three Trios is a variation of Triple Triad. The game is played by two players, Red and Blue. 
The game starts with Red. Each player is dealt an equal hand of cards from the given card 
configuration. The cards are dealt alternating to each player. Each card has a unique name, 
and has four attack values, for North, South, East, and West. 

The grid consists of card cells and hole cells, and starts with no cards on it. It has an odd 
number of card cells. Cards can be played to empty card cells but not to hole cells. Starting grid
configuration is determined by a configuration file.

Currently, there is one model implementation that determines gameplay and rules, however, 
additional variants can be created by implementing the ThreeTriosModel interface.

# Quick Start:
Play the game in ThreeTrios.java by following the steps below:

1. Create and initialize a model using the path to a board configuration file and a card 
configuration file

`ThreeTriosModel model = new ThreeTriosGameModel();`

`initializeModel(boardPath, cardPath, model);`

2. Create two players. Players can either be a human player or machine player. If the player is a 
machine player, it must be initialized with a strategy that it will use to choose moves. 

`ThreeTriosPlayerActions redPlayer = new ThreeTriosMachinePlayer(model, new LeastFlippedCards());`

`ThreeTriosPlayerActions bluePlayer = new ThreeTriosHumanPlayer(model);`

3. Create two views corresponding to the two players, initializing them with the model. 

`ThreeTriosView redView = new ThreeTriosGameView(model);`

`ThreeTriosView blueView = new ThreeTriosGameView(model);`

4. Create two controllers corresponding to the two players, initializing them with the model and
a player and corresponding view

`ThreeTriosGameFeatures redController = new ThreeTriosController(model, redView, redPlayer);`

`ThreeTriosGameFeatures blueController = new ThreeTriosController(model, blueView, bluePlayer);`

5. Begin the game!

`model.startGame()`

# System Components:
Everything related to game implementation is contained within the `cs3500.threetrios.model` package.

# Subcomponents: 
## Model: 
- Cell: Can either be a card cell or a hole cell. The grid of the game board is made up of cells. 
- Card: Can either be in a player hand or on the board. Each card must have a unique name, and is
always owned by either the Red player or the Blue player. Ownership can be transferred during
gameplay.
- Player: The model contains two players, the Red player and the Blue player. The game always
starts with the Red player. Each player has access to its own hand of cards, and can play to the
board when it is their turn. 

## View
- ThreeTriosView: an interface that represents the entire view for one player of the game. It is 
implemented with the ThreeTriosGameView, which contains the view for both player hands and
the game board.
- ThreeTriosHand: represents the two hands that are depicted on each view. Implemented by an
AbstractThreeTriosHand which has subclasses for the distinct red hand and blue hand. 
- ThreeTriosBoard: Represents the game board, or grid, portion of the view. Implemented by 
ThreeTriosGameBoard. 
- ThreeTriosCellView: represents each individual card or cell that is visible on both the game
board and hands. Implemented by AbstractCellCardView which has subclasses for a card view and 
cell view, which have distinct properties. 

## Controller
- ThreeTriosGameFeatures: interface whose inheritors manage all gameplay for the game. This
includes communicating between the model and the view, ensuring that a player can play a card,
ensuring that players know when it is their turn, and facilitating game end behavior. 

## Player
- ThreeTriosPlayerActions: facilitates communication between the controller, view, and the player.
Implemented by an AbstractThreeTriosPlayer, which has subclasses for the human and machine players.

## Strategy
- ThreeTriosStrategy: represents a strategy that can be used to make a move in the game. 

## Main (ThreeTrios)
- BoardConfigReader: Reads board configuration files to initialize the model grid.
- CardConfigReader: Reads card configuration files to initialize the game's cards.
- Plays the game!

# Organization: 
- `src.config` contains all board and card configuration files
- `cs3500.threetrios` contains all implementation for the ThreeTrios game.
- `cs3500.threetrios.model` package contains the entire model/gameplay implementation.
- `cs3500.threetrios.view` package contains the view for displaying the game board.
- `cs3500.threetrios.strategy` package contains strategies for the game.
- `cs3500.threetrios.controller` package contains the controller for the gameplay.
- `cs3500.threetrios.player` package contains the player features. 
- `test` contains all test methods for the ThreeTrios game.

# Invariants: 
The grid will always have an odd number of card cells. This is ensured in the ThreeTriosGameModel
constructor because it calls `dealCards()` which calls `numCardCells()`, which throws an exception
for an even number of card cells.

# Board Configurations
- Board with no holes: `src.config.noHolesBoard.txt`
- Invalid board - even number of card cells: `src.config.evenCardCellsBoard`
- Board where all card cells can reach each other: `src.config.connectedBoard`
- Board where two groups of card cells cannot reach each other: `src.config.disconnectedBoard`

# Card Configurations
- `src.config.smallCard.txt` has enough cards for the board at `src.config.noHolesBoard.txt`, but 
not enough for the board at `src.config.connectedBoard.txt`
- `src.config.cards.txt` has enough cards for all the board configurations

# Changes for Part 2:
1. Updated ThreeTriosModel to have a startGame method instead of starting everything in the
constructor. 
2. Updated ThreeTriosModel to return the size of the grid (i.e number of cells).
3. Updated ThreeTriosModel to return the contents of a cell at a given coordinate.
4. Updated ThreeTriosModel to return the contents of a players hand given a player color.
5. Updated ThreeTriosModel to return the owner of a card in a cell at a given coordinate.
6. Updated ThreeTriosModel to be able to check whether a cell at a given coordinate can be 
played to by the current player.
7. Updated ThreeTriosModel to be able to observe how many cards will be flipped if card is played.
8. Updated ThreeTriosModel to calculate the score at any given point for a given player.
9. Updated the play card functionality in ThreeTriosModel to take in a row and column coordinate.
10. Update the canPlay method in ThreeTriosModel to check if the given coordinate is a valid
grid coordinate.
11. Move the board config reader and card config reader classes out of the model and into the 
controller. 

# HW6 Extra Credit
1. Implemented Strategy 3 (named LeastFlippedCards in `src.cs3500.threetrios.strategy`, testing is 
in `test.cs3500.threetrios.ThreeTriosStrategyTest`)
2. Implemented a strategy that can take in two other strategies, then determine which recommended
move will flip the most opponent cards. (named MostFlippedBetweenTwo in 
`src.cs3500.threetrios.strategy`, testing is in `test.cs3500.threetrios.ThreeTriosStrategyTest`)

# Changes for Part 3
1. Updated the view so that a player cannot click their opponent's hand. 
2. Updated the model to have an initializeGame and startGame method to separate when the model
is getting the necessary information to set up the game and when the game has actually started. 
3. Updated the model to throw an IllegalStateException if the player plays to a hole cell or a cell
   that is already played to.
4. Updated the model to hold a list of subscribers to notify about turn changes and end of game.

# Explanations of new classes (i.e classes for controller implementation)
- ThreeTriosGameFeatures: Actions for the game to be played. Implemented by ThreeTriosController,
  which takes in the current game model to be played, view, and a player.
- ThreeTriosController: Subscribed as a listener to the model and player. Each player uses
  its own controller. Allows cards to be played to the board, notifies turn changes and refreshes 
  game view to reflect current game state, and notifies the end of the game.
- ThreeTriosPlayerActions: Actions that can be taken by players to play the game. Players can be
  Human Players or Machine Players. Each player is associated with a PlayerColor to ensure they
  can only play from their respective hand.
- ThreeTriosHumanPlayer: Actions that can be taken by a human player. Ensures that it is this
  player's turn, allows player to choose a card, and choose a cell to play to. Unable to select
  a card or cell on the view when it is not their turn.
- ThreeTriosMachinePlayer: Actions that can be taken by a machine player. Uses a ThreeTriosStrategy
  to select a move. When the turn changes to the PlayerColor associated with the MachinePlayer,
  a card and cell is selected using the ThreeTriosStrategy and played. Cards or cells cannot be
  selected on the view.
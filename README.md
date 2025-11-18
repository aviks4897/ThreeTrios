Class Invariant: 

If the cell state of a grid cell is Block, it cannot be modified at any point in the code.

Overview: 

The ThreeTriosGame is multiplayer card game where players place cards on a grid. The objective of the game is to have the most number of cards belonging to that playerColor. 
Some prerequisites for using this code include understanding that each part of the grid has a cell state and a card value associated with it. Another prerequisite is 
understanding that the game has to be loaded through configuration files for the grid and for the card deck. 

Quick start:

public static void main(String[] args) throws IOException {
TTGModel<SimpleCard> ttgModel = new SoloTTGModel("src/easyboard.config","src/largeCardBase.config");
TTGView ttgView = new SoloTTGView(ttgModel);
ttgModel.startGame();
ttgModel.placeCard(0,0,0);
ttgModel.battle();
ttgModel.placeCard(0,1,1);
ttgModel.battle();
System.out.println(ttgView.toString());
}

Key Components: 

Some of the key components of the game are that the grid is a 2d array of GridCells. Each gridcell consists of a cell state
which is represented by either Filled, Unfilled, or a Block and a card value which is instantiated to null. Based on a gridcell's cardstate
a playerColor has the opportunity to play to that gridcell. Another key component of the game is the DeckCreator and GridCreator classes.
They are used to read the data from the configuration files and are required to start the game. 

Key Subcomponents: 

Some of the key subcomponents of the game are the GameState and the Pair classes. The GameState class allows us to keep track of the 
state at which the game is in, which includes Start, Place, Battle, and End. The Pair class allows us to keep track of the row and column number 
of cards that were flipped over as a result of the battle phase, such that a combo battle phase can occur.

Source Organization:

The various configuration files are within the src. The various classes and interfaces that assist the model are 
within the model package which is contained in the CS3500.threetrios package. The various class and interface that assists
the view is within the view package which is contained in the CS3500.threetrios package.

Changes Part 2:

For this assignment we added several new classes and interfaces. We did our best to 
follow the View features pattern, separating our View with its frame into a separate class
and each feature, the panels and their buttons on the Frame, 
into their own classes. Additionally, we put our features listener component
into its own interface and had it implemented by each feature in the view.
Our view only takes the non-mutable methods from the model to set up the game. 

We changed our description of the GridCells class to make it more descriptive on
how our coordinate system works exactly. Some things we fell short on is sticking with
the use of concrete classes. We didn't change our implementation for the Player enum
by using an interface and relied mostly on classes to do our work. We will attempt to
make use of proper abstraction in the future and hopefully have a properly abstracted and
designed MVC at the end.

Interface:
    - Firstly, we added our FeatureListener interface which contains the logic 
    - for what should happen if a button is clicked in both the hand of our playerColor
    - and grid.

Classes:

    - GridPanel Class: A representation of the grid and a subclass of JPanel
    - of the game that uses the actual grid 
    - from the model to display the current state of the game. It accounts for the holes, filled
    - and unfulled cells.
    - HandPanel Class: A representation of the hands of both the players of the game
    - that uses both players hands to show the current state of the game
    - ThreeTriosGUI class: A subclass of the JFrame class that represents the window of the game.

Configurations: 

    - To run the game, to use a machine, type in strategy1 or strategy2 in the configs and human
      to initialize a human player. If no args are provided, the game defaults to a human vs human
      game. 

Changes Part 3:
In the final section of fully meshing together our Model, View and Controller we performed
a significant amount of refactoring. 

Firstly, we created our features interface to be implemented
by the controller, and then used that to interact with all the clickButton methods in the 
handPanel and gridPanel classes, where it would then inform the model of the changes and the model
would update the view. This follows the Observer patter and allows for strong decoupling between
all components of our MVC architecture.

Next, we created a modelFeatures interface to define methods in the model that should interact
with both controller and the view. This included our addListeners method, which subscribed
the controller as a listener to our model, and other ones like displayTurn() which outputted
when it was a user's turn.

In our controller we made it possible for both the machinePlayer and human player to function,
with our machinePlay() function interacting with the model and performing the necessary strategy. It would
check what the passed-in Player interface's type, either machine or human, and output
the right coordinates to call in the place function, which simply placed the card.

We added a Player interface, which was implemented by both the MachinePlayer class and
HumanPlayer class in order to specify to the controller what type of player was playing.

Lastly, we further expanded on our GUI to make it function accordingly with the model. It now
flips all cards in the right fashion and can perform all different types of games, including 
human vs human, machine vs human, and machine vs machine. 

We allowed this to happen in our command line, with our ThreeTrios class acting
as the method for running the game and based on the passed command line, creating
either a human or machine player, and the strategy associated with it.






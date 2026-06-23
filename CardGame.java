
// Description: Interface for a card game
// Author: Sergio Martinez Sanz
// Date Modified: 06/23/2026

public interface CardGame {


    // prepares all necessary data structures to start the simulation
    // sets all variables to default values
    void setupGame();

    // runs a full game simulation by repeatedly executing turns
    // by calling playTurn() several times
    //void runSimulation();

    //prints the results of the simulation
    //includes: number of wins per player, ties and number of rounds
    //void printResults();

    // calculates the score of both players
    int getScore(Card[] hand);
    int getScore1();
    int getScore2();

    // checks the scores are in between the values needed
    String checkScore();

    String getPlayerChoice();

    void playGame();

    boolean isGameOver();


    
    
}

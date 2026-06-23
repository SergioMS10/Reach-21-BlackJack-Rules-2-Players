
// Author: Sergio Martinez Sanz
// Date Modified: 06/23/2026
import java.util.Scanner;

public abstract class PlayBlackJack extends DeckOfCards implements CardGame {

    protected Card hand1[];
    protected Card hand2[];
    private int score;
    protected int score1;
    protected int score2;
    protected int hand1Size;
    protected int hand2Size;
    protected boolean gameOver;

    @Override
    public boolean isGameOver() {
        return gameOver;
    }

    @Override
    public void setupGame() {
        System.out.println("Shall we play? (" + getClass().getSimpleName() + ")");
        System.out.println("");
        score1 = 0;
        score2 = 0;
        hand1Size = 1;
        hand2Size = 1;

        fillDeck();
        shuffleDeck();
        hand1 = new Card[hand1Size];
        hand2 = new Card[hand2Size];

        for (int i = 0; i < hand1.length; i++) {
            hand1[i] = drawCard();
            hand2[i] = drawCard();
        }
    }

    @Override
    public int getScore(Card[] hand) {
        int localScore = 0;
        int aces = 0;

        for (Card card : hand) {
            int rank = card.getRank();
            if (rank == 1 )
            { 
                aces++;
                localScore += 1;
            }
            else if (rank >= 10) {
                localScore += 10;
            } else {
                localScore += rank;
            }
        }

        for (int i = 0; i < aces; i++) {
            if (localScore + 10 <= 21) {
                localScore += 10;
            }
        }
        return localScore;

    }

    @Override
    public int getScore1() {
        score1 = getScore(hand1);
        return score1;
    }

    @Override
    public int getScore2() {
        score2 = getScore(hand2);
        return score2;
    }

    @Override
    public String checkScore() {

        if (score > 21) {
            return "LOSE";
        } else if (score == 21) {
            return "WIN";
        } else {
            return "DRAW";
        }
    }

    public String getPlayerChoice(Scanner scanner, String playerName, int score) {
        System.out.println(playerName + ", your current score is: " + score);
        System.out.println("Would you like to 'Draw' a card or 'Stay'?");
        return scanner.nextLine();
    }

    public void displayHand1() {
        System.out.println("Player 1's hand:");
        for (Card card : hand1) {
            System.out.println(card.toString());
        }
    }

    public void displayHand2() {
        System.out.println("Player 2's hand:");
        for (Card card : hand2) {
            System.out.println(card.toString());
        }
    }
}

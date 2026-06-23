
import java.util.Arrays;
import java.util.Scanner;

public class BlackJack extends PlayBlackJack {

    @Override
    public String getPlayerChoice() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void playGame() {
        Scanner input = new Scanner(System.in);
        //PLAYER 1
        displayHand1();
        String result1 = checkScore();

        switch (result1) {
            case "LOSE" ->
                System.out.println("Player 1 loses!");
            case "WIN" ->
                System.out.println("Player 1 wins!");
            default -> {
                String choice1 = getPlayerChoice(input, "Player 1", getScore1());
                if (choice1.equalsIgnoreCase("Draw")) {
                    hand1Size++;
                    Card newCard = drawCard();
                    hand1 = Arrays.copyOf(hand1, hand1Size);
                    hand1[hand1Size - 1] = newCard;
                    System.out.println("Player 1 draws a card: " + newCard);
                    displayHand1();
                    getScore(hand1);
                    if (getScore1() > 21) {
                        System.out.println("your score is: " + score1);
                        System.out.println("Player 1 loses!");
                        gameOver = true;
                        return;
                    } else if (getScore1() == 21) {
                        System.out.println("your score is: " + score1);
                        System.out.println("Player 1 wins!");
                        gameOver = true;
                        return;
                    } else {
                        System.out.println("your score is: " + score1);
                    }

                    //PLAYER2
                    displayHand2();
                    String result2 = checkScore();

                    switch (result2) {
                        case "LOSE" ->
                            System.out.println("Player 2 loses!");
                        case "WIN" ->
                            System.out.println("Player 2 wins!");
                        default -> {
                            String choice2 = getPlayerChoice(input, "Player 2", getScore2());
                            if (choice2.equalsIgnoreCase("Draw")) {

                                hand2Size++;
                                Card newCard2 = drawCard();
                                hand2 = Arrays.copyOf(hand2, hand2Size);
                                hand2[hand2Size - 1] = newCard2;
                                System.out.println("Player 2 draws a card: " + newCard2);
                                displayHand2();
                                getScore(hand2);
                                if (getScore2() > 21) {
                                    System.out.println("your score is: " + score2);
                                    System.out.println("Player 2 loses!");
                                    gameOver = true;
                                } else if (getScore2() == 21) {
                                    System.out.println("your score is: " + score2);
                                    System.out.println("Player 2 wins!");
                                    gameOver = true;
                                } else {
                                    System.out.println("your score is: " + score2);
                                }
                            } else if (choice2.equalsIgnoreCase("Stay")) {
                            }
                        }
                    }

                } else if (choice1.equalsIgnoreCase("Stay")) {
                    //PLAYER2
                    String result2 = checkScore();

                    switch (result2) {
                        case "LOSE" ->
                            System.out.println("Player 1 loses!");
                        case "WIN" ->
                            System.out.println("Player 2 wins!");
                        default -> {
                            String choice2 = getPlayerChoice(input, "Player 2", getScore2());
                            if (choice2.equalsIgnoreCase("Draw")) {

                                hand2Size++;
                                Card newCard2 = drawCard();
                                hand2 = Arrays.copyOf(hand2, hand2Size);
                                hand2[hand2Size - 1] = newCard2;
                                System.out.println("Player 2 draws a card: " + newCard2);
                                displayHand2();
                                getScore(hand2);
                                if (getScore2() > 21) {
                                    System.out.println("your score is: " + score2);
                                    System.out.println("Player 2 loses!");
                                    gameOver = true;
                                } else if (getScore2() == 21) {
                                    System.out.println("your score is: " + score2);
                                    System.out.println("Player 2 wins!");
                                    gameOver = true;
                                } else {
                                    System.out.println("your score is: " + score2);
                                }
                            } else if (choice2.equalsIgnoreCase("Stay")) {
                            }
                        }
                    }

                }
            }
        }

    }

}


// Description: Card class representing a playing card
// Author: Sergio Martinez Sanz
// Date Modified: 06/23/2026
public class PlayAGame {

    public static void main(String[] args) {

        CardGame game = new BlackJack();
        game.setupGame();
        while (!game.isGameOver()) {
            game.playGame();
        }
    }
}


package irrgarten.Main;

import irrgarten.*;
import irrgarten.UI.TextUI;

public class MainDebug {
    public static void main(String[] args) {
        
       System.out.println("\nStarting deterministic game...");

        TextUI view = new TextUI();
        Game game = new Game(2, true);    // debug=true

        // Movimientos prefijados para los dos jugadores.
        Directions[] p1 = {
            Directions.RIGHT, Directions.DOWN, Directions.DOWN,
            Directions.RIGHT, Directions.RIGHT, Directions.UP,
            Directions.UP, Directions.RIGHT
        };

        Directions[] p2 = {
            Directions.DOWN, Directions.RIGHT, Directions.DOWN,
            Directions.RIGHT, Directions.UP, Directions.RIGHT,
            Directions.RIGHT, Directions.DOWN
        };

        int turn = 0;

        // Mientras no termine y tengamos movimientos
        while (!game.finished() && turn < p1.length) {

            System.out.println("\n-- Player 1 turn " + turn + " --");
            game.nextStep(p1[turn]);
            view.showGame(game.getGameState());

            if (game.finished()) break;

            System.out.println("\n-- Player 2 turn " + turn + " --");
            game.nextStep(p2[turn]);
            view.showGame(game.getGameState());

            turn++;
        }

        // Resultado final
        if (game.finished()) {
            System.out.println("\nGame finished! We have a winner!");
        } else {
            System.out.println("\nGame finished! No winner reached the exit.");
        }
    }
}

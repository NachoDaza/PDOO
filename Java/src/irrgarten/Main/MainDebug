

public static void main(String[] args) {
    System.out.println("\nStarting deterministic game...");
    TextUI view = new TextUI();
    Game game = new Game(2, true);                                                             // debug=true -> usa configureLabyrinthDebug

    // Secuencia predefinida de movimientos
    Directions[] movesPlayer1 = {Directions.RIGHT, Directions.DOWN, Directions.DOWN, Directions.RIGHT, Directions.RIGHT};
    Directions[] movesPlayer2 = {Directions.DOWN, Directions.RIGHT, Directions.DOWN, Directions.RIGHT, Directions.DOWN};

    int turn = 0;
    while (!game.finished() && turn < movesPlayer1.length) {
                                                                                            // Turno jugador 1
        game.currentPlayerIndex = 0;
        game.currentPlayer = game.players.get(0);
        game.nextStep(movesPlayer1[turn]);
        view.showGame(game.getGameState());

                                                                                            // Turno jugador 2
        game.currentPlayerIndex = 1;
        game.currentPlayer = game.players.get(1);
        game.nextStep(movesPlayer2[turn]);
        view.showGame(game.getGameState());

        turn++;
    }

    if (game.finished()) {
        System.out.println("\nGame finished! We have a winner!");
    } else {
        System.out.println("\nGame finished! No winner reached the exit.");
    }
}

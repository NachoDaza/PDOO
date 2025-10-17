//Prueba de la practica 2

package irrgarten;

import java.util.ArrayList;

public class TestP2 {

    private static final int NORMAL_CREATION = 3;                               //Atributos de clase privados (constantes)
    private static final int EXIT_ROW = 7;
    private static final int EXIT_COL = 7;
    private static final int N_ROWS = 8;
    private static final int N_COLS = 8;

    public static void main(String[] args) {

        System.out.println("\nCreating players...");
        ArrayList<Player> players = new ArrayList<Player>();                    //Creo los players y los muestro

        for (int i = 0; i < NORMAL_CREATION; i++) {
            
            Player player = new Player((char) ('0' + i),Dice.randomIntelligence(),Dice.randomStrength());
            players.add(player);
            System.out.println(player);
        }

        System.out.println("\nCreating labyrinth...");                          //Creo laberinto y muestro
        Labyrinth labyrinth = new Labyrinth(N_ROWS, N_COLS, EXIT_ROW, EXIT_COL);
        System.out.println(labyrinth);

        System.out.println("\nAdding monsters...");                             //Creo monsters y muestro
        ArrayList<Monster> monsters = new ArrayList<Monster>();

        for (int i = 0; i < NORMAL_CREATION; i++) {
            
            Monster monster = new Monster("Monster " + i, Dice.randomIntelligence(), Dice.randomStrength());
            monsters.add(monster);
            labyrinth.addMonster(Dice.randomPos(N_ROWS), Dice.randomPos(N_COLS), monster);
            System.out.println(monster);
        }

        System.out.println("\nLabyrinth after adding monsters:");               //Muestro estado actual del laberinto
        System.out.println(labyrinth);

        System.out.println("\nCreating 2 players game...");                     //Creo un juego
        //Game game = new Game(2);
    }
}

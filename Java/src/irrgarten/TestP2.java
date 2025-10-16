//Prueba de la practica 2

package irrgarten;

public class TestP2 {
    
    private static final int N_PLAYERS = 4;
    
    public static void main(String[] args){
        
        Game gameTest = new Game(N_PLAYERS);                                    //Creacion del laberinto
        System.out.println("\nGame created. Finished: " + gameTest.finished()); //Mostrar si ha finalizado
        GameState gameInfo = gameTest.getGameState();                           //Crear GameState
        System.out.println("\nGame labyrinth: " + gameInfo.getLabyrinth());     //Imprimir GameState
        System.out.println("\nGame players: " + gameInfo.getPlayers());
        System.out.println("\nGame monsters: " + gameInfo.getMonsters());
        System.out.println("\nCurrent player: " + gameInfo.getCurrentPlayer());
        System.out.println("\nGame players: " + gameInfo.getPlayers());
        System.out.println("\nWinner: " + gameInfo.getWinner());
        System.out.println("\nGame log: " + gameInfo.getLog());
        
        //Cuando este implementado el nextStep y SpreadPlayers entonces puedo ir avanzando y mostrando laberinto
        //Tampoco se genera el laberinto porque addblock no esta implementado
    }
}

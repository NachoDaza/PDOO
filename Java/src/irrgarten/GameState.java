//Esta clase permitirá, de forma muy sencilla, almacenar una representación del estado completo del juego

package irrgarten;

class GameState{
    
    private String labyrinth;                    //Atributos de instancia privados
    private String players;
    private String monsters;
    private int currentPlayer;
    private boolean winner;
    private String log;
    
    GameState(String labyrinth, String players, String monsters, int currentPlayer, boolean winner, String log){
        
        this.labyrinth = labyrinth;
        this.players = players;
        this.monsters = monsters;
        this.currentPlayer = currentPlayer;
        this.winner = winner;
        this.log = log;
    }
    public String getLabyrinth(){                //Metodos Getters de Java
        
        return labyrinth;
    }
    public String getPlayers(){
        
        return players;
    }
    public String getMonsters(){
        
        return monsters;
    }
    public int getCurrentPlayer(){
        
        return currentPlayer;
    }
    public boolean getWinner(){
        
        return winner;
    }
    public String getLog(){
        
        return log;
    }
}

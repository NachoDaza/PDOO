
package irrgarten;
import java.util.ArrayList;

public class Game {
    
    private static final int MAX_ROUNDS = 10;                                   //Atributo de clase privado y constante
    private static final int N_ROWS = 8;                                        //Constantes para el tamanio del laberinto
    private static final int N_COLS = 8;
    private static final int N_MONSTERS = 8;
    private static final int N_BLOCKS = 16;
    private static final int MAX_LENGTH = 3;
    private static final String INITIAL_NAME = "Monster #";
    
    private int currentPlayerIndex;                                             //Atributos privados de instancia
    private String log;
    
    private ArrayList<Player> players;                                          //Array de players privado, surge de la relacion
    private Player currentPlayer;                                               //Atributo privado de la relacion tb
    private ArrayList<Monster> monsters;
    private Labyrinth labyrinth;            
    
    public Game(int nplayers){                                                  //Constructor
        
        this.players = new ArrayList<>(nplayers);                               //Se fija el tamanio del array
        for(int i=0; i<nplayers; i++){                                          //Bucle para meter a los players
            
            char number = (char)('0' + i);                                      //Convertir el indice del jugador a char
            Player player = new Player(number,Dice.randomIntelligence(),Dice.randomStrength());
            this.players.add(i,player);
        }
        this.currentPlayerIndex = Dice.whoStarts(nplayers);                     //Ver quien empieza
        this.currentPlayer = players.get(this.currentPlayerIndex);
        this.monsters = new ArrayList<>();                                      //Inicializar contenedor monsters
        this.labyrinth = new Labyrinth(N_ROWS, N_COLS, Dice.randomPos(N_ROWS),Dice.randomPos(N_COLS));      //Inicializar laberinto
        this.log = "\n";
        this.configureLabyrinth();                                              //Llamada a metodo propio
        this.labyrinth.spreadPlayers(this.players.toArray(new Player[0]));      //Llamada a metodo de Labyrinth, hay que hacer conv.
    }                                                                           //Entre el arraylist que tenemos y el Player[] players
    public boolean finished(){                                                  //Metodo que delega y dice si ha acabado el juego
        
        return this.labyrinth.haveAWinner();
    }
    public boolean nextStep(Directions preferredDirection){                     //Mas adelante se hara
        
        throw new UnsupportedOperationException();
    }
    public GameState getGameState(){                                            //Crea instancia GameState con toda la info
        
        return new GameState(this.labyrinth.toString(), this.players.toString(), 
                this.monsters.toString(), this.players.size(), this.finished(), this.log);
    }
    private void configureLabyrinth(){                                          //Configura el labyrinth
        
        for(int i=0; i<N_MONSTERS; i++){
            
            String monsterName = INITIAL_NAME + (char)('0' + i);
            Monster monster = new Monster(monsterName,Dice.randomIntelligence(),Dice.randomStrength());
            this.labyrinth.addMonster(Dice.randomPos(N_ROWS), Dice.randomPos(N_COLS), monster);
            this.monsters.add(monster);
        }
        for(int i=0; i<N_BLOCKS; i++){                                          //Esto cuidado, no esta bien
        
            this.labyrinth.addBlock(Orientation.HORIZONTAL, Dice.randomPos(N_ROWS), Dice.randomPos(N_COLS), Dice.randomPos(MAX_LENGTH));
            this.labyrinth.addBlock(Orientation.VERTICAL, Dice.randomPos(N_ROWS), Dice.randomPos(N_COLS), Dice.randomPos(MAX_LENGTH));
        }
    }
    private void nextPlayer(){                                                  //Para pasar de jugador
        
        this.currentPlayerIndex = (this.currentPlayerIndex + 1) % this.players.size();      //Para tener en cuenta el modulo (vuelta)
        this.currentPlayer = this.players.get(this.currentPlayerIndex);                     //Obtengo el jugador y actualizo
    }
    private Directions actualDirection(Directions preferredDirection){          //Se hace despues
        
        throw new UnsupportedOperationException();
    }
    private GameCharacter combat(Monster monster){                              //Se hace despues
        
        throw new UnsupportedOperationException();
    }
    private void manageReward(GameCharacter winner){                            //Se hace despues
        
        throw new UnsupportedOperationException();
    }
    private void manageResurrection(){                                          //Se hace despues
        
        throw new UnsupportedOperationException();
    }
    private void logPlayerWon(){                                                //Indica que el jugador gano
        
        this.log += "Player won\n";
    } 
    private void logMonsterWon(){                                               //Indica que el monster gano
        
        this.log += "Monster won\n";
    }
    private void logResurrected(){                                              //Indica resurreccion del jugador
        
        this.log += "Player resurrected\n";
    }
    private void logPlayerSkipTurn(){                                           //Indica turno perdido por muerte
        
        this.log += "Player dead, lose turn\n";
    }
    private void logPlayerNoOrders(){                                           //Indica jugador no siguio ordenes (no pudo)
        
        this.log += "Player did not follow orders\n";
    }
    private void logNoMonster(){                                                //Indica movimiento a celda vacia o fallido
        
        this.log += "Player moved to an empty cell or could not move\n";
    }
    private void logRounds(int rounds, int max){                                //Indica se ha alcanzado numero max de rondas combate
        
        this.log += "Max combat rounds reached\n";
    }
}                                                                               

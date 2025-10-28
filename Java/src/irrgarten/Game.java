
package irrgarten;
import java.util.ArrayList;

public class Game {
    
    private static final int MAX_ROUNDS = 10;                                   //Atributo de clase privado y constante
    private static final int N_ROWS = 8;                                        //Constantes que he puesto yo 
    private static final int N_COLS = 8;
    private static final int N_MONSTERS = 8;
    private static final int N_BLOCKS = 5;
    private static final int MAX_LENGTH = 3;
    private static final String INITIAL_NAME = "Monster #";
    
    private int currentPlayerIndex;                                             //Atributos privados de instancia
    private String log;
    
    private ArrayList<Player> players;                                          //Array de players privado, surge de la relacion
    private Player currentPlayer;                                               //Atributo privado de la relacion tb
    private ArrayList<Monster> monsters;
    private Labyrinth labyrinth;            
    
    public Game(int nplayers, boolean debug){                                                  //Constructor
        
    this.players = new ArrayList<>(nplayers);                               //Se fija el tamanio del array
    if(!debug){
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
    }else{
        
        this.configureLabyrinthDebug(); 
    }
    }                                                                           //Entre el arraylist que tenemos y el Player[] players
    public boolean finished(){                                                  //Metodo que delega y dice si ha acabado el juego
        
        return this.labyrinth.haveAWinner();
    }
    public boolean nextStep(Directions preferredDirection){                     //Metodo para avanzar al jugador y devuelve false si no ha acabado
        
        this.log = "";                                                          //Se resetea el mensaje
        boolean dead = this.currentPlayer.dead();
        if(!dead){
            
            Directions direction = actualDirection(preferredDirection);         //Se obtiene direccion a seguir
            if(direction != preferredDirection) logPlayerNoOrders();            //Si no es la misma manda mensaje
            Monster monster = this.labyrinth.putPlayer(direction,this.currentPlayer);       //Se mueve jugador
            if(monster == null) logNoMonster();                                             //Si no hay monster
            else{
                
                GameCharacter winner = combat(monster);                                     //Combate
                manageReward(winner);                                                       //Recompensa
            }
        }else{
            manageResurrection();                                               //Si esta muerto se mira resucitar
        }
        if(!finished()) nextPlayer();                                          //Si no ha acabado se pasa al siguiente jugador
        return finished();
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
        for(int i=0; i<N_BLOCKS; i++){                                          //Esto cuidado, yo me invento MAX_LENGTH y Orientation
        
            this.labyrinth.addBlock(Orientation.HORIZONTAL, Dice.randomPos(N_ROWS), Dice.randomPos(N_COLS), MAX_LENGTH);
            this.labyrinth.addBlock(Orientation.VERTICAL, Dice.randomPos(N_ROWS), Dice.randomPos(N_COLS), MAX_LENGTH);
        }
    }
    private void configureLabyrinthDebug(){

        players.clear();                                            // --- Inicializar jugadores con stats fijos ---
        Player player1 = new Player('1', 5.0f, 7.0f);
        Player player2 = new Player('2', 6.0f, 6.5f);
        players.add(player1);
        players.add(player2);
        monsters.clear();                                         // --- Inicializar monstruos con stats fijos ---
        Monster monster1 = new Monster("Goblin", 3.0f, 4.0f);
        Monster monster2 = new Monster("Orc", 5.0f, 5.5f);
        monsters.add(monster1);
        monsters.add(monster2);
    
        labyrinth = new Labyrinth(5, 5, 4, 4);                         // 5x5 con salida en (4,4)    // --- Crear laberinto determinista ---
    
        labyrinth.putPlayer2D(-1, -1, 0, 0, player1);                // --- Colocar jugadores en posiciones fijas ---
        labyrinth.putPlayer2D(-1, -1, 0, 1, player2);
    
        labyrinth.addMonster(2, 2, monster1);                        // --- Colocar monstruos en posiciones fijas ---
        labyrinth.addMonster(3, 1, monster2);
    
        labyrinth.addBlock(Orientation.HORIZONTAL, 1, 2, 2);          // --- Colocar bloques fijos ---
        labyrinth.addBlock(Orientation.VERTICAL, 2, 4, 2);   
    
        currentPlayerIndex = 0;                                        // --- Determinar jugador que empieza ---
        currentPlayer = players.get(currentPlayerIndex);
    
        log = "\n";                                                 // --- Inicializar log ---
    }
    private void nextPlayer(){                                                  //Para pasar de jugador
        
        this.currentPlayerIndex = (this.currentPlayerIndex + 1) % this.players.size();      
        this.currentPlayer = this.players.get(this.currentPlayerIndex);                    
    }
    private Directions actualDirection(Directions preferredDirection){          //Metodo que segun pos jugador actual devuelve direcc.
        
        int currentRow = this.currentPlayer.getRow();
        int currentCol = this.currentPlayer.getCol();
        ArrayList<Directions> validMoves = this.labyrinth.validMoves(currentRow, currentCol);
        return this.currentPlayer.move(preferredDirection, validMoves);
    }
    private GameCharacter combat(Monster monster){                              //Combate entre monster y player (player starts)
    
        int rounds = 0;
        GameCharacter winner = GameCharacter.PLAYER;                            //Predispone ganador player
        float playerAttack = this.currentPlayer.attack();                       //Obtiene player attack
        boolean lose = monster.defend(playerAttack);                            //Es false si sobrevive y se reduce su salud
        while(!lose && rounds < MAX_ROUNDS){                                    //Mientras alguno sobreviva (lose = false)
            
            winner = GameCharacter.MONSTER;                                     //Ahora ataca monster
            rounds++;
            float monsterAttack = monster.attack();
            lose = this.currentPlayer.defend(monsterAttack);
            if(!lose){
                
                playerAttack = this.currentPlayer.attack();                     //Esto no se porque se calcula siempre si no cambia... (el monster si)
                winner = GameCharacter.PLAYER;
                lose = monster.defend(playerAttack);
            }
        }
        logRounds(rounds, MAX_ROUNDS);                                          
        return winner;
    }
    private void manageReward(GameCharacter winner){                            //Metodo que controla la recompensa y mensajes tras combate
        
        if(winner == GameCharacter.PLAYER){
            
            this.currentPlayer.receiveReward();
            logPlayerWon();
        }else logMonsterWon();
    }
    private void manageResurrection(){                                          //Metodo para ver si un jugador resucita
        
        if(Dice.resurrectPlayer()){
            
            this.currentPlayer.resurrect();
            logResurrected();
        }else logPlayerSkipTurn();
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
    private void logRounds(int rounds, int max){                                //Indica se han completado n rondas del combate
        
        this.log += "Completed " + rounds + "/" + max + " combat rounds\n";
    }
}                                                                               

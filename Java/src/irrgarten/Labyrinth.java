
package irrgarten;
import java.util.ArrayList;                 //Para importar funciones de arrays

public class Labyrinth {
    
    private static final char BLOCK_CHAR = 'X';             //Atributos de clase privados constantes
    private static final char EMPTY_CHAR = '-';
    private static final char MONSTER_CHAR = 'M';
    private static final char COMBAT_CHAR = 'C';
    private static final char EXIT_CHAR = 'E';
    private static final int ROW = 0;
    private static final int COL = 1;
    private static final int PUT_PLAYER_OLD = -1;
    
    private int nRows;                                      //Atributos de instancia privados
    private int nCols;
    private int exitRow;
    private int exitCol;
    
    private Monster[][] monsters;                           //Atributos que surgen de la relacion con las tablas
    private Player[][] players;
    private char[][] labyrinth;       
    
    public Labyrinth(int nRows, int nCols, int exitRow, int exitCol){           //Constructor
        
        this.nRows = nRows;
        this.nCols = nCols;
        this.exitRow = exitRow;
        this.exitCol = exitCol;
        this.monsters = new Monster[this.nRows][this.nCols];                    //Inicializar las matrices
        this.players = new Player[this.nRows][this.nCols];
        this.labyrinth = new char[this.nRows][this.nCols];
        for(int i=0; i<this.nRows; i++){                                        //Solo preparo la matriz labyrinth, las otras son null
            
            for(int j=0; j<this.nCols; j++){
                
                labyrinth[i][j] = EMPTY_CHAR;
            }
        }
        this.labyrinth[exitRow][exitCol] = EXIT_CHAR;
    }
    public void spreadPlayers(Player[] players){                                //Recorre players y pone 2D
        
        for(int i=0; i<players.length; i++){
            
            int[] pos = randomEmptyPos();
            putPlayer2D(PUT_PLAYER_OLD, PUT_PLAYER_OLD, pos[ROW], pos[COL], players[i]);    //Esto devuelve un monster, que hago con el¿?
        }
    }
    public boolean haveAWinner(){                                               //Metodo que devuelve true si un player esta en exit
        
        return this.players[this.exitRow][this.exitCol] != null;
    }
    @Override                                                                   //Para sobrescribir el metodo
    public String toString(){                                                   //Para mostrar labyrinth en pantalla
        
        String visualLabyrinth = "\n";
        for(int i=0; i<this.nRows; i++){
            
            for(int j=0; j<this.nCols; j++){
                visualLabyrinth += "          " + this.labyrinth[i][j] + "      ";
            }
            visualLabyrinth += "\n";
        } 
        return visualLabyrinth;
    }
    public void addMonster(int row, int col, Monster monster){                  //Metodo para insertar monsters
        
        if(this.emptyPos(row, col)){
            
            set(row,col,MONSTER_CHAR);                            
            this.monsters[row][col] = monster;
            monster.setPos(row,col);
        }
    }
    public Monster putPlayer(Directions direction, Player player){              //Metodo que mueve el player y devuelve monster
           
        int oldRow = player.getRow();
        int oldCol = player.getCol();
        int[] newPos = dir2Pos(oldRow, oldCol, direction);
        return putPlayer2D(oldRow, oldCol, newPos[ROW], newPos[COL], player);
    }
    public void addBlock(Orientation orientation, int startRow, int startCol, int length){          //Agrega bloque al laberinto
        
        int incRow = 0;
        int incCol = 0;
        if(orientation == Orientation.VERTICAL) incRow = 1; 
        else incCol = 1;
        int row = startRow;
        int col = startCol;
        while(posOK(row,col) && emptyPos(row,col) && length > 0){
            
            set(row,col,BLOCK_CHAR);                                            //He tenido que agregar este metodo
            length -=1;
            row +=incRow;
            col +=incCol;
        }
    }
    public ArrayList<Directions>validMoves(int row, int col){                   //Devuelve arraylist con direcciones validas
        
        ArrayList<Directions> output = new ArrayList<>();
        if(canStepOn(row+1, col)) output.add(Directions.DOWN);
        if(canStepOn(row-1, col)) output.add(Directions.UP);
        if(canStepOn(row, col+1)) output.add(Directions.RIGHT);
        if(canStepOn(row, col-1)) output.add(Directions.LEFT);
        return output;
    }
    private void set(int row, int col, char c){                                 //Metodo setter para labyrinth
        
        if(posOK(row,col))this.labyrinth[row][col] = c;
    }
    private boolean posOK(int row, int col){                                    //Metodo para ver si la casilla esta dentro de dim.
        
        if(row >= 0 && row < this.nRows && col >=0 && col < this.nCols) return true;
        return false;
    }
    private boolean emptyPos(int row, int col){                                 //Metodo para ver si esta vacia la casilla
        
        if(this.posOK(row,col) && this.labyrinth[row][col] == EMPTY_CHAR && !exitPos(row,col)) return true;
        return false;
    }
    private boolean monsterPos(int row, int col){                               //Metodo para ver si hay un monster en la casilla
        
        if(this.posOK(row,col) && this.labyrinth[row][col] == MONSTER_CHAR) return true;
        return false;
    }
    private boolean exitPos(int row, int col){                                  //Metodo para ver si hay casilla salida
        
        if(this.posOK(row,col) && this.labyrinth[row][col] == EXIT_CHAR) return true;
        return false;
    }
    private boolean combatPos(int row, int col){                                //Metodo para ver si hay casilla combate
        
        if(this.posOK(row,col) && this.labyrinth[row][col] == COMBAT_CHAR) return true;
        return false;
    }
    private boolean canStepOn(int row, int col){                                //Devuelve true si se puede avanzar
        
        if(this.emptyPos(row,col) || this.exitPos(row,col) || this.monsterPos(row,col)) return true;
        return false;
    }
    private void updateOldPos(int row, int col){                                //Actualiza casilla tras paso de jugador
        
        if(this.posOK(row,col)){
            
            if(this.combatPos(row,col)) set(row,col,MONSTER_CHAR);
            else set(row,col,EMPTY_CHAR);
        }
    }
    private int[] dir2Pos(int row, int col, Directions direction){              //Metodo para ver a que casilla se avanzaria
                                                                                //Pone que no hay que comprobar casillas fuera rango
        if(direction == Directions.DOWN) return new int[] {row+1,col};
        if(direction == Directions.UP) return new int[] {row-1,col};
        if(direction == Directions.LEFT) return new int[] {row,col-1};
        if(direction == Directions.RIGHT) return new int[] {row,col+1};
        return new int[] {row,col};                                             //Por si no es direccion valida
    }
    private int[] randomEmptyPos(){                                             //Genera con Dice pos y col random hasta que 
                                                                                // dicha casilla este vacia
        int row, col;
        do{
            row = Dice.randomPos(this.nRows);
            col = Dice.randomPos(this.nCols);
        }while(!this.emptyPos(row,col));
        
        return new int[] {row,col};
    }
    private Monster putPlayer2D(int oldRow, int oldCol, int row, int col, Player player){       //Pone player 2d
        
        Monster output = null;                                                  //Inicializa monster null
        
        if(canStepOn(row,col)){                                                 //Si se puede mover...
            
            if(posOK(oldRow, oldCol)){                                          //Si posOk
                
                Player p = this.players[oldRow][oldCol];                        //Guarda el player
                if(p == player){
                    
                    updateOldPos(oldRow, oldCol);                               //Actualiza posicion antigua
                    this.players[oldRow][oldCol] = null;                        //Quita de players la antigua casilla
                }
            }
            boolean monsterPos = monsterPos(row, col);                          //Si en la nueva hay monster
            if(monsterPos){
                
                set(row, col, COMBAT_CHAR);                                     //Inicia combate poniendo casilla combate
                output = this.monsters[row][col];                               //Devuelve el monster a combatir
            }else{
                
                char number = player.getNumber();
                set(row,col,number);                                            //Si no hay monster pues pone al player
            }
            this.players[row][col] = player;                                    //Actualiza el nuevo player
            player.setPos(row, col);             
        }
        return output;
    }
    protected void setFuzzyPlayer(Player p){                                    // metodo necesario p4, mete fuzzyplayer al 
                                                                                // hacer resurrect de un player
        if (posOK(p.getRow(), p.getCol())) this.players[p.getRow()][p.getCol()]= p; 
    }
}


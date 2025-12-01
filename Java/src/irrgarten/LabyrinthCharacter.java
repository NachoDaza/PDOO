// Clase abstracta que generaliza para players y monsters

package irrgarten;

abstract class LabyrinthCharacter {                                             // clase abstracta generaliza players y monsters
    
    private final static int NULL = -1;                                         // atrb de clase para evitar numero magico
    
    private String name;    
    private float intelligence;
    private float strength;
    private float health;
    private int row;
    private int col;
    
    public LabyrinthCharacter(String name, float intelligence, float strength, float health){       // constructor
        
        this.name = name;
        this.intelligence = intelligence;
        this.strength = strength;
        this.health = health;
        this.row = NULL;
        this.col = NULL;
    }
    public LabyrinthCharacter(LabyrinthCharacter other){                        // constructor copia
        
        this.name = other.name;                                                 // tiene acceso a name
        this.intelligence = other.getIntelligence();
        this.strength = other.getStrength();
        this.health = other.getHealth();
        this.row = other.getRow();
        this.col = other.getCol();
    }
    public boolean dead(){                                                      // generaliza a monster y player
        
        return this.health <= 0;                                                // devuelve true si esta muerto
    }
    public int getRow(){
        
        return this.row;
    }
    public int getCol(){
        
        return this.col;
    }
    protected float getIntelligence(){                                          // solo visible por propia clase, subclases y paquete
        
        return this.intelligence;
    }
    protected float getStrength(){
        
        return this.strength;
    }
    protected float getHealth(){
        
        return this.health;
    }
    protected void setHealth(float health){
        
        this.health = health;
    }
    public void setPos(int row, int col){                                       // generaliza a ambos el setter de posicion
        
        this.row = row;
        this.col = col;
    }
    @Override
    public String toString(){                                                   // generaliza el formato toString
        
        return "\nName: " + this.name + ", intelligence " + this.intelligence + ", strength " + this.strength + 
                ", health " + this.health + ", pos (r-c) " + this.row + "-" + this.col;
    }
    protected void gotWounded(){
        
        this.health -= 1;                                                       // reduce en 1 la salud
    }
    public abstract float attack();                                             // metodos abstractos publicos
    public abstract boolean defend(float attack);
}


package irrgarten;
import java.util.ArrayList;                          //Para importar funciones de arrays

class Player{

  private static final int MAX_WEAPONS = 2;          //Constantes como atributos privados de clase
  private static final int MAX_SHIELDS = 3;
  private static final int INITIAL_HEALTH = 10;
  private static final int HITS2LOSE = 3;
  private static final int NULL = -1;
  private static final int CONSECUTIVE_HITS_INITIAL = 0;
  private static final String INITIAL_NAME = "Player #";
  
  private ArrayList<Weapon> weapons;                 //Atributos privados (array) por la relacion con las clases Weapon y Shield
  private ArrayList<Shield> shields;
  
  private String name;                               //Resto de atributos de instancia
  private char number;
  private float intelligence;
  private float strength;
  private float health;
  private int row;
  private int col;
  private int consecutiveHits;

  public Player(char number, float intelligence, float strength){

    this.name = INITIAL_NAME + number;
    this.number = number;
    this.intelligence = intelligence;
    this.strength = strength;
    this.health = INITIAL_HEALTH;
    this.row = NULL;
    this.col = NULL;
    this.consecutiveHits = CONSECUTIVE_HITS_INITIAL;
    this.weapons = new ArrayList<>();                        //Para inicializar los array de instancia
    this.shields = new ArrayList<>();
  }
  public void resurrect(){                                   //Metodo que resucita a un player

    this.health = INITIAL_HEALTH;
    this.consecutiveHits = CONSECUTIVE_HITS_INITIAL;
    this.weapons.clear();                                    //Limpia un array mas eficiente que un while size != 0
    this.shields.clear();
  }
  public int getRow(){                                       //Metodos consultores

    return this.row;
  }
  public int getCol(){

    return this.col;
  }
  public char getNumber(){

    return this.number;
  }
  public void setPos(int row, int col){                        //Metodo modificador de la fila y columna

    this.row = row;
    this.col = col;
  }
  public boolean dead(){                                        //Metodo para ver si esta vivo el jugador (true si esta muerto)

    return this.health <= 0;
  }
  public Directions move(Directions direction, ArrayList<Directions> validMoves){              //Metodo que se hara mas adelante

    throw new UnsupportedOperationException();
  }
  public float attack(){                                        //Devuelve la fuerza + la suma de la fuerza de sus armas

    return this.strength + this.sumWeapons();
  }
  public boolean defend(float receivedAttack){

    return this.manageHit(receivedAttack);
  }
  public void receiveReward(){                                    //Metodo que se hara mas adelante

    throw new UnsupportedOperationException();
  }
  @Override                                                     //Para sobrescribir el metodo
  public String toString(){

    return "\nName " + this.name + " , number " + this.number + " , intelligence " + this.intelligence 
      + " , strength " + this.strength + " , health " + this.health + " , pos r-c " + this.row + "," 
      + this.col + ", consecutive hits " + this.consecutiveHits + " weapons " + this.weapons
      + " , shields " + this.shields;
  }
  private void receiveWeapon(Weapon w){                            //Metodo que se hara mas adelante

    throw new UnsupportedOperationException();
  }
  private void receiveShield(Shield s){                            //Metodo que se hara mas adelante

    throw new UnsupportedOperationException();
  }
  private Weapon newWeapon(){                                      //Metodo que crea un arma llamando al random de Dice

    return new Weapon(Dice.weaponPower(), Dice.usesLeft());
  }
  private Shield newShield(){

    return new Shield(Dice.shieldPower(), Dice.usesLeft());        //Metodo que crea un shield llamando al random de Dice
  }
  private float sumWeapons(){                                      //Metodo que calcula la suma de los attack de todas las armas del array

    float totalWeapons = 0.0f;
    for(int i=0; i < this.weapons.size(); i++){

      totalWeapons += this.weapons.get(i).attack();
    }
    return totalWeapons;
  }
  private float sumShields(){                                      //Metodo que calcula la suma de los protect de todas los escudos del array

    float totalShields = 0.0f;
    for(int i=0; i < this.shields.size(); i++){

      totalShields += this.shields.get(i).protect();
    }
    return totalShields;
  }
  private float defensiveEnergy(){                                  //Metodo que calcula la suma de sumShield + intelligence

    return this.sumShields() + this.intelligence;
  }
  private boolean manageHit(float receivedAttack){                  //Se vera mas adelante

    throw new UnsupportedOperationException();
  }
  private void resetHits(){                                          //Hace reset de consecutive hits

    this.consecutiveHits = CONSECUTIVE_HITS_INITIAL;
  }
  private void gotWounded(){                                          //Decrementa la salud en 1

    this.health -= 1;
  }
  private void incConsecutiveHits(){                                  //Aumenta los hits consecutivos en 1

    this.consecutiveHits += 1;
  }
}

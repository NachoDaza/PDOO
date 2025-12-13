
package irrgarten;
import java.util.ArrayList;                                                     //Para importar funciones de arrays

class Player extends LabyrinthCharacter{

  private static final int MAX_WEAPONS = 2;                                     //Constantes como atributos privados de clase
  private static final int MAX_SHIELDS = 3;
  private static final int INITIAL_HEALTH = 10;
  private static final int HITS2LOSE = 3;
  private static final int CONSECUTIVE_HITS_INITIAL = 0;
  private static final String INITIAL_NAME = "Player #";
  
  private ArrayList<Weapon> weapons;                                            //Atributos privados (array) por la relacion con las clases Weapon y Shield
  private ArrayList<Shield> shields;
  
  private WeaponCardDeck weaponCardDeck;                                        // atributos de las cartas
  private ShieldCardDeck shieldCardDeck;
  
  private char number;
  private int consecutiveHits;

  public Player(char number, float intelligence, float strength){

    super(INITIAL_NAME + number, intelligence, strength, INITIAL_HEALTH);       // delega en superclase abstracta
    this.number = number;                                                       // y completa su constructor
    this.consecutiveHits = CONSECUTIVE_HITS_INITIAL;
    this.weapons = new ArrayList<>();                                           //Para inicializar los array de instancia
    this.shields = new ArrayList<>();
    this.weaponCardDeck = new WeaponCardDeck();                                 //Inicializar las barajas
    this.shieldCardDeck = new ShieldCardDeck();
  }
  public Player(Player other){
      
    super(other);
    this.number = other.number;
    this.consecutiveHits = other.consecutiveHits;
    this.weapons = new ArrayList<>();                                           // no copia arrays, solo se usa en resurrect
    this.shields = new ArrayList<>();                                           // y como hay que quitarle armas y escudos pues no problema
    this.weaponCardDeck = new WeaponCardDeck();
    this.shieldCardDeck = new ShieldCardDeck();
  }
  public void resurrect(){                                                      //Metodo que resucita a un player

    setHealth(INITIAL_HEALTH);                                                  // usa setter de la superclase abstracta
    this.consecutiveHits = CONSECUTIVE_HITS_INITIAL;
    this.weapons.clear();                                                       //Limpia un array mas eficiente que un while size != 0
    this.shields.clear();
  }
  public char getNumber(){

    return this.number;
  }
  public Directions move(Directions direction, ArrayList<Directions> validMoves){    //Metodo que devuelve direccion a mover

    int size = validMoves.size();
    boolean contained = validMoves.contains(direction);                         //Si no contiene la direccion y size>0
    if(size > 0 && !contained){
        
        Directions firstElement = validMoves.get(0);                            //Se devuelve la primera valida
        return firstElement;
    }
    return direction;                                                           //Sino mantiene la dada
  }
  @Override                                                                     // para sobrescribir metodo abstracto
  public float attack(){                                                        //Devuelve la fuerza + la suma de la fuerza de sus armas

    return getStrength() + this.sumWeapons();                                   // usa consultor de superclase abstracta
  }
  @Override                                                                     // para sobrescribir metodo abstracto
  public boolean defend(float receivedAttack){

    return this.manageHit(receivedAttack);
  }
  public void receiveReward(){                                                  //Metodo que recibe reward basado en Dice

    int wReward = Dice.weaponsReward();
    int sReward = Dice.shieldsReward();
    for(int i=1; i<=wReward; i++){
        
        Weapon wnew = newWeapon();
        receiveWeapon(wnew);
    }
    for(int i=1; i<=sReward; i++){
        
        Shield snew = newShield();
        receiveShield(snew);
    }
    int extraHealth = Dice.healthReward();
    setHealth(getHealth() + extraHealth);
  }
  @Override                                                                     //Para sobrescribir el metodo
  public String toString(){                                                     // utiliza el toString de la superclase y completa

    return super.toString() + ", number " + this.number + ", consecutive hits " 
            + this.consecutiveHits + " \nweapons " + this.weapons + " , shields " + this.shields;
  }
  private void receiveWeapon(Weapon w){                                         //Metodo que agrega arma y quizas descarta las otras

    for(int i=this.weapons.size()-1; i >=0; i--){                               //Se recorre el array de weapons y se ve si se descartan
        
        Weapon wi = this.weapons.get(i);                                        //Se recorre de atras hacia alante porque sino falla (se saltan)
        if(wi.discard()){
            
            this.weapons.remove(i);                                             //Se descartan las que salgan que si
        }
    }
    int size = this.weapons.size();                                             //Si no supera el tamaño del array se agrega el arma
    if(size < MAX_WEAPONS) this.weapons.add(w);
  }
  private void receiveShield(Shield s){                                         //Metodo que agrega escudo y quizas descarta los otros

    for(int i=this.shields.size()-1; i >= 0; i--){
        
        Shield si = this.shields.get(i);
        if(si.discard()){
            
            this.shields.remove(i);
        }
    }
    int size = this.shields.size();
    if(size < MAX_SHIELDS) this.shields.add(s);
  }
  private Weapon newWeapon(){                                                   //Metodo que crea un arma llamando al random de Dice

    //return new Weapon(Dice.weaponPower(), Dice.usesLeft());
    return this.weaponCardDeck.nextCard();                                      // Deberia usarse esto para implementar del todo la baraja de cartas
  }
  private Shield newShield(){

    //return new Shield(Dice.shieldPower(), Dice.usesLeft());                     //Metodo que crea un shield llamando al random de Dice
    return this.shieldCardDeck.nextCard();                                      // Deberia usarse esto para implementar del todo la baraja de cartas
  }
  protected float sumWeapons(){                                                 //Metodo que calcula la suma de los attack de todas las armas del array

    float totalWeapons = 0.0f;
    for(int i=0; i < this.weapons.size(); i++){

      totalWeapons += this.weapons.get(i).attack();
    }
    return totalWeapons;
  }
  protected float sumShields(){                                                 //Metodo que calcula la suma de los protect de todas los escudos del array

    float totalShields = 0.0f;
    for(int i=0; i < this.shields.size(); i++){

      totalShields += this.shields.get(i).protect();
    }
    return totalShields;
  }
  protected float defensiveEnergy(){                                            //Metodo que calcula la suma de sumShield + intelligence

    return this.sumShields() + getIntelligence();
  }
  private boolean manageHit(float receivedAttack){                              //Metodo para cuando se recibe dmg

    float defense = defensiveEnergy();                          
    if(defense < receivedAttack){                                               //Si supera la defensa se recibe daño y se incrementan hits cons.
        
        gotWounded();
        incConsecutiveHits();
    }else resetHits();                                                          //Si se defiende se resetean hits consecutivos
    if(this.consecutiveHits == HITS2LOSE || dead()){                            //Si esta muerto o se supera maximo hits consecutivos...
        
        resetHits();
        return true;
    }
    return false;
  }
  private void resetHits(){                                                     //Hace reset de consecutive hits

    this.consecutiveHits = CONSECUTIVE_HITS_INITIAL;
  }
  private void incConsecutiveHits(){                                            //Aumenta los hits consecutivos en 1

    this.consecutiveHits += 1;
  }
}

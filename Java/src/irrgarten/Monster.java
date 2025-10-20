
package irrgarten;

class Monster {
    
    private static int INITIAL_HEALTH = 5;            //Atributo de clase privado
    private final static int NULL = -1;               //Atributo de clase privado y constante para fuera del tablero
    private String name;                              //Atributos privados
    private float intelligence;
    private float strength;
    private float health;
    private int row;
    private int col;
    
    public Monster(String name, float intelligence, float strength){      //Constructor con parametros row y col por defecto
        
        this.name = name;
        this.intelligence = intelligence;
        this.strength = strength;
        this.health = INITIAL_HEALTH;
        this.row = NULL;
        this.col = NULL;
    }    
    public boolean dead(){                                  //Metodo publico que devuelve true si el monstruo esta muerto
        
        return this.health <= 0;
    }
    public float attack(){
        
        return Dice.intensity(this.strength);               //Metodo publico que llama a un metodo de Dice (publico)
    }
    public boolean defend(float receivedAttack){            //Metodo que recibe un ataque en un monster si esta vivo, false si sobrevive
        
        boolean isDead = dead();
        if(!isDead){
            
            float defensiveEnergy = Dice.intensity(this.intelligence);
            if(defensiveEnergy < receivedAttack){
                
                gotWounded();
                isDead = dead();
            }
        }
        return isDead;
    }
    public void setPos(int row, int col){                   //Modificador unico de row/col
        
        this.row = row;
        this.col = col;
    }
    @Override                                               //Para sobrescribir el metodo
    public String toString(){                               //Muestra la informacion del objeto monstruo
        
        return "\nName: " + this.name + ", intelligence " + this.intelligence + ", strength " + this.strength + 
                ", health " + this.health + ", pos (r-c) " + this.row + "-" + this.col;
    }
    private void gotWounded(){                              //Reduce en 1 la salud del monster
        
        this.health -= 1;
    }
}

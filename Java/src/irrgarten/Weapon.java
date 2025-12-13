//Esta clase representa las armas que utiliza el jugador en los ataques durante los combates.

package irrgarten;

class Weapon extends CombatElement {            // ahora es parte de la generalizacion
    
    public Weapon(float power, int uses){       // constructor llamando a super (constructor de la clase abstracta)

        super(power,uses);
    }
    public float attack(){                      // metodo publico que delega en metodo de la clase abstracta padre
        
        return produceEffect();
    }
    @Override                                   //Se usa para sobrescribir el toString y concatena con el de la clase padre
    public String toString(){
        
        return "W" + super.toString() + "      ";
    }
}



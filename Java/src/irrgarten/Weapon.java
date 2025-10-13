//Esta clase representa las armas que utiliza el jugador en los ataques durante los combates.

package irrgarten;

class Weapon {    

    private float power;                        //Atributos de instancia privados
    private int uses;
    
    Weapon(float power, int uses){

        this.power = power;
        this.uses = uses;
    }
    public float attack(){                    //Método de instancia publico que devuelve float
        
        if(uses > 0){
            
            uses--;
            return power;
        }else return 0.0f;
    }
    @Override                                //Se usa para sobrescribir el toString
    public String toString(){
        
        return "\nW[" + power + ", " + uses + "]";
    }
    public boolean discard(){                // Metodo publico que devuelve bool y usa la clase Dice
            
        return Dice.discardElement(uses);
    }
}



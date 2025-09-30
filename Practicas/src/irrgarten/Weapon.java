//Esta clase representa las armas que utiliza el jugador en los ataques durante los combates.

package irrgarten;

class Weapon {

    private float power;
    private int uses;
    
    Weapon(float power, int uses){

        this.power = power;
        this.uses = uses;
    }
    public float attack(){
        
        if(uses > 0){
            
            uses--;
            return power;
        }else return 0.0f;
    }
    @Override
    public String toString(){
        
        return "\nW[" + power + ", " + uses + "]";
    }
    public boolean discard(){
        
        return Dice.discardElement(uses);
    }
}



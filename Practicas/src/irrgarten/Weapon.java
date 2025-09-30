//Esta clase representa las armas que utiliza el jugador en los ataques durante los combates.

package irrgarten;

class Weapon {

    private float power;
    private int uses;
    private final static int MAX_USES = 5;
    private final static int MIN_USES = 0;
    private final static float MAX_POWER = 1.0f;
    
    Weapon(float power, int uses){
    
        if(uses > MIN_USES && uses <= MAX_USES)this.uses = uses;
        else this.uses = 0;
    }
    public float attack(){
        
        if(uses > MIN_USES){
            
            uses--;
            return power;
        }else return 0.0f;
    }
    public String toString(){
        
        return "\nW[" + power + ", " + uses + "]";
    }
    
}

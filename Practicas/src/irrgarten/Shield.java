//Esta clase representa los escudos que utiliza el jugador cuando se defiende de un ataque de un monstruo.

package irrgarten;

class Shield {
    
    private int uses;
    private float protection;
    
    Shield(float protection, int uses ){
        
        this.protection = protection;
        this.uses = uses;
    }
    public float protect(){
        
        if(uses > 0){
            
            uses--;
            return protection;
        }else return 0.0f;
    }
    @Override
    public String toString(){
        
        return "\nS[" + protection + ", " + uses + "]";
    }
    public boolean discard(){
        
        return Dice.discardElement(uses);
    }
}




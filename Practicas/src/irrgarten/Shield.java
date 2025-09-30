//Esta clase representa los escudos que utiliza el jugador cuando se defiende de un ataque de un monstruo.

package irrgarten;

class Shield {
    
    private int uses;
    private float protection;
    
    Shield(int uses, float protection){
        
        this.uses = uses;
        this.protection = protection;
    }
    public float protect(){
        
        if(uses > 0){
            
            uses--;
            return protection;
        }else return 0.0f;
    }
    public String toString(){
        
        return "\nS[" + protection + ", " + uses + "]";
    }
}

// Clase que generaliza elementos comunes entre Shield y Weapon

package irrgarten;

abstract class CombatElement {                              // clase abstracta
    
    private float effect;                                   // generaliza aspectos comunes shield y weapon
    private int uses;
    
    public CombatElement(float effect, int uses){           // constructor
        
        this.effect = effect;
        this.uses = uses;
    }
    protected float produceEffect(){                        // generaliza attack y protect (aunque luego subclases llaman)
        
        if(this.uses > 0){
            
            this.uses--;
            return this.effect;
        }else return 0.0f;
    }
    public boolean discard(){                               // generaliza discard
        
        return Dice.discardElement(this.uses);
    }
    @Override
    public String toString(){                               // generaliza toString que luego llaman las subclases
        
        return "[" + this.effect + ", " + this.uses + "]";
    }    
}

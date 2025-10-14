//Esta clase representa los escudos que utiliza el jugador cuando se defiende de un ataque de un monstruo.

package irrgarten;

class Shield {
    
    private int uses;                                            //Atributos de instancia privados
    private float protection;
    
    Shield(float protection, int uses ){                        //Constructor
        
        this.protection = protection;
        this.uses = uses;
    }
    public float protect(){                                    //Metodo de instancia publico que devuelve un float
        
        if(uses > 0){
            
            uses--;
            return protection;
        }else return 0.0f;
    }
    @Override                                                //Para sobrescribir el tostring
    public String toString(){
        
        return "\nS[" + protection + ", " + uses + "]";
    }
    public boolean discard(){                                //Metodo de instancia publico que devuelve un bool y usa metodo de clase Dice
        
        return Dice.discardElement(uses);
    }
}




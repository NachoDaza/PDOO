//Esta clase representa los escudos que utiliza el jugador cuando se defiende de un ataque de un monstruo.

package irrgarten;

class Shield extends CombatElement {                       // ahora es parte de la generalizacion
       
    public Shield(float protection, int uses ){            // llama a super para llamar al constructor de la superclase abstracta
        
        super(protection, uses);
    }
    public float protect(){                                //Metodo de publico que delega en la superclase abstracta
        
        return produceEffect();
    }
    @Override                                              //Para sobrescribir el tostring y concatena con el de la superclase
    public String toString(){
        
        return "S" + super.toString() + "      ";
    }
}




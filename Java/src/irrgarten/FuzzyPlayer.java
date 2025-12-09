//subclase de player que representa jugadores robots tras su resurreccion

package irrgarten;
import java.util.ArrayList;

public class FuzzyPlayer extends Player{
    
    public FuzzyPlayer(Player other){
        
        super(other);
    }
    @Override
    public Directions move(Directions direction, ArrayList<Directions> validMoves){
        
        Directions preference = super.move(direction, validMoves);
        return Dice.nextStep(preference, validMoves, getIntelligence());
    }
    @Override                                                                   // sobrescribe el de superclase
    public float attack(){
        
        return Dice.intensity(getStrength()) + sumWeapons();                    // suma de las armas + intensity con su strength
    }
    @Override                                                                   // sobrescribe el de superclase
    protected float defensiveEnergy(){
        
        return Dice.intensity(getIntelligence()) + sumShields();                // suma de los shields + intensity con su intelligence
    }
    @Override                                                                   // sobrescribe el de superclase
    public String toString(){
        
        return "\nFuzzy " + super.toString();                                   // llama al de la superclase y modifica
    }
}

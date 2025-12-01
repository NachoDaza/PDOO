//subclase de player que representa jugadores robots tras su resurreccion

/*Es importante que reflexiones sobre el hecho de que al resucitar una instancia de Player deberá ser
sustituida por una de FuzzyPlayer . En el código no se produce la transformación de un objeto en
otro sino que se crea uno nuevo y este deberá sustituir al antiguo en todos los lugares donde sea
referenciado. Comprueba los lugares donde guardas referencias a jugadores y añade la
funcionalidad necesaria para realizar las actualizaciones necesarias relacionadas con la resurrección
y conversión de jugadores. Para ello puedes añadir métodos (no aparecen en el diagrama de clases)
que implementen esta funcionalidad. Consulta con tu profesor si tienes dudas relacionas con este
aspecto.
*/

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

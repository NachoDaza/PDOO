
package irrgarten;

public class WeaponCardDeck extends CardDeck<Weapon>{
    
    @Override
    protected void addCards(){
        
        addCard(new Weapon(2.0f, 3));       // agrego 4 cartas de armas
        addCard(new Weapon(1.5f, 2));
        addCard(new Weapon(3.0f, 1));
        addCard(new Weapon(0.5f, 5));
    }
}

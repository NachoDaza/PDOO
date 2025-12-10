
package irrgarten;

public class ShieldCardDeck extends CardDeck<Shield>{
    
    @Override
    protected void addCards(){
        
        addCard(new Shield(1.0f, 3));           // agrego 4 cartas de escudo
        addCard(new Shield(1.5f, 2));
        addCard(new Shield(2.0f, 1));
        addCard(new Shield(0.5f, 5));
    }
}

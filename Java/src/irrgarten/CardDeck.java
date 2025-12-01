// clase abstracta para la baraja de cartas
package irrgarten;
import java.util.ArrayList;
import java.util.Collections;                           // incorpora el shuffle para barajar

abstract class CardDeck <T extends CombatElement> {     // define clase abstracta con tipo T que solo puede ser tipo COMBATELEMENT
    
    private ArrayList<T> cardDeck;                      
    
    public CardDeck(){                                  // constructor
        
        cardDeck = new ArrayList();
    }
    protected abstract void addCards();                 // metodo abstracto
    protected void addCard(T card){                     // agrega carta
        
        cardDeck.add(card);
    }
    public T nextCard(){                                // devuelve siguiente carta
        
        if(cardDeck.isEmpty()){                         // si no hay
            
            addCards();                                 // agrega cartas
            Collections.shuffle(cardDeck);              // y baraja
        }
        T nextCard = cardDeck.get(0);                   // coge la primera
        cardDeck.remove(0);                             // la elimina
        return nextCard;                                // y la devuelve
    }
}

//Prueba del test P1

package irrgarten;

public class TestP1 {
    
    private static final int REPETICIONES = 100, PRUEBAS = 5, USES1 = 4, USES2 = 2;          //Para evitar numeros magicos hago constantes
    private static int contadorResurreccion = 0, contadorDescartes = 0, contadorDescartes2 = 0;    //Contadores adicionales
    
    public static void main(String[] args){
        
        Directions left = Directions.LEFT;                                                   //Prueba de los enum
        Directions right = Directions.RIGHT;
        Directions up = Directions.UP;
        Directions down = Directions.DOWN;
        Orientation orientation1 = Orientation.VERTICAL;
        Orientation orientation2 = Orientation.HORIZONTAL;
        GameCharacter player1 = GameCharacter.PLAYER;
        GameCharacter monster1 = GameCharacter.MONSTER;
        
        Weapon weapon1 = new Weapon(Dice.weaponPower(), Dice.usesLeft());                    //Prueba de la clase weapon y algun metodo de la clase Dice
        System.out.println("Arma creada" + weapon1.toString() + ". Ataque: " + weapon1.attack()
         + ". Se descarta: " + weapon1.discard() + ". Estado final" + weapon1.toString());
        
        Shield shield1 = new Shield(Dice.shieldPower(), Dice.usesLeft());                    //Prueba de la clase shield y algun metodo de la clase Dice
        System.out.println("Escudo creado" + shield1.toString() + ". Proteccion: " + shield1.protect()
         + ". Se descarta: " + shield1.discard() + ". Estado final" + shield1.toString());
        
        for(int i = 0; i < REPETICIONES; i++){                                                //Prueba de las probabilidades de la clase Dice
            if(Dice.resurrectPlayer()) contadorResurreccion++;
            if(Dice.discardElement(USES1)) contadorDescartes++;
            if(Dice.discardElement(USES2)) contadorDescartes2++;
        }
        System.out.println("Resurrecciones: " + contadorResurreccion + "/" + REPETICIONES);
        System.out.println("Descartes de " + USES1 + " usos: " + contadorDescartes + "/" + REPETICIONES);
        System.out.println("Descartes de " + USES2 + " usos: " + contadorDescartes2 + "/" + REPETICIONES);
        System.out.println("Prueba de " + PRUEBAS + " randoms:");
        for(int i=0; i < PRUEBAS; i++){                                                        //Prueba normal del random de otros metodos de la clase Dice
            
            System.out.println("Int. " + Dice.randomIntelligence() + "    St. " + Dice.randomStrength() 
            + "    WRew. " + Dice.weaponsReward() + "    ShRew. " + Dice.shieldsReward() + "    HRew. "
             + Dice.healthReward() + "    Uses left " + Dice.usesLeft() + "    WP. " + Dice.weaponPower()
             + "    SP. " + Dice.shieldPower());
        }
    }
}

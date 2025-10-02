//Prueba del test P1

package irrgarten;

public class TestP1 {
    
    private static final int REPETICIONES = 100, PRUEBAS = 5;
    private static int contadorResurreccion = 0, contadorDescartes = 0;
    
    public static void main(String[] args){
        
        Directions left = Directions.LEFT;
        Directions right = Directions.RIGHT;
        Directions up = Directions.UP;
        Directions down = Directions.DOWN;
        Orientation orientation1 = Orientation.VERTICAL;
        Orientation orientation2 = Orientation.HORIZONTAL;
        GameCharacter player1 = GameCharacter.PLAYER;
        GameCharacter monster1 = GameCharacter.MONSTER;
        
        Weapon weapon1 = new Weapon(Dice.weaponPower(), Dice.usesLeft());
        System.out.println("Arma creada" + weapon1.toString());
        System.out.println("Ataque: " + weapon1.attack());
        System.out.println("Se descarta: " + weapon1.discard());
        System.out.println("Estado final" + weapon1.toString());
        
        Shield shield1 = new Shield(Dice.shieldPower(), Dice.usesLeft());
        System.out.println("Escudo creada" + weapon1.toString());
        System.out.println("Proteccion: " + weapon1.attack());
        System.out.println("Se descarta: " + weapon1.discard());
        System.out.println("Estado final" + weapon1.toString());
        
        for(int i = 0; i < REPETICIONES; i++){
            
            if(Dice.resurrectPlayer()) contadorResurreccion++;
            int usos = Dice.usesLeft();
            if(Dice.discardElement(usos)) contadorDescartes++;
        }
        System.out.println("Resurrecciones: " + contadorResurreccion + "/" + REPETICIONES);
        System.out.println("Descartes: " + contadorDescartes + "/" + REPETICIONES);
        System.out.println("Prueba de " + PRUEBAS + " randoms:");
        for(int i=0; i < PRUEBAS; i++){
            
            System.out.println("Inteligencia " + Dice.randomIntelligence() + " fuerza " + Dice.randomStrength() 
            + " weapon reward " + Dice.weaponsReward() + " shield reward " + Dice.shieldsReward() + " health reward "
             + Dice.healthReward() + " uses left " + Dice.usesLeft() + " weapon power " + Dice.weaponPower()
             + " shield power " + Dice.shieldPower());
        }
    }
}

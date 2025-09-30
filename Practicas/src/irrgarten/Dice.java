//Esta clase tiene la responsabilidad de tomar todas las decisiones que dependen del azar en el juego.

package irrgarten;

import java.util.Random;

public class Dice {
   
    private final static int MAX_USES = 5;
    private final static float MAX_INTELLIGENCE = 10.0f;
    private final static float MAX_STRENGTH = 10.0f;
    private final static float RESURRECT_PROB = 0.3f;
    private final static int WEAPONS_REWARD = 2;
    private final static int SHIELDS_REWARD = 3;
    private final static int HEALTH_REWARD = 5;
    private final static int MAX_ATTACK = 3;
    private final static int MAX_SHIELD = 2;
    private static Random generator = new Random();
    
    public static int randomPos(int max){
        
        return generator.nextInt(max);
    }
    public static int whoStarts(int nplayers){
        
        return generator.nextInt(nplayers);
    }
    public static float randomIntelligence(){
        
        return generator.nextFloat() * MAX_INTELLIGENCE;
    }
    public static float randomStrength(){
        
        return generator.nextFloat() * MAX_STRENGTH;
    }
    public static boolean resurrectPlayer(){
        
        return generator.nextBoolean();
    }
}

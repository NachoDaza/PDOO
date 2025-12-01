//Esta clase tiene la responsabilidad de tomar todas las decisiones que dependen del azar en el juego.

package irrgarten;

import java.util.Random;                                       //Para incluir el random
import java.util.ArrayList;

public class Dice {
   
    private final static int MAX_USES = 5;                     //Atributos de clase privados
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
        
        return generator.nextInt(nplayers);                  //Genera un numero entero entre 0 y nplayers
    }
    public static float randomIntelligence(){
        
        return generator.nextFloat() * MAX_INTELLIGENCE;      //Genera float entre 0 y 1 (excluye el 1) y se multiplica por MAX_INTELLIGENCE
    }
    public static float randomStrength(){
        
        return generator.nextFloat() * MAX_STRENGTH;
    }
    public static boolean resurrectPlayer(){
        
        return generator.nextFloat() < RESURRECT_PROB;      //Genera entre 0 y 1 (excluye el 1) y si es menor que RESURRECT_PROB devuelve true
    }
    public static int weaponsReward(){

        return generator.nextInt(WEAPONS_REWARD + 1);      //Genera entre 0 y WEAPONS_REWARD incluido
    }
    public static int shieldsReward(){

        return generator.nextInt(SHIELDS_REWARD + 1);
    }
    public static int healthReward(){

        return generator.nextInt(HEALTH_REWARD + 1);
    }
    public static float weaponPower(){
        
        return generator.nextFloat() * MAX_ATTACK;
    }
    public static float shieldPower(){
        
        return generator.nextFloat() * MAX_SHIELD;
    }
    public static int usesLeft(){

        return generator.nextInt(MAX_USES + 1);
    }
    public static float intensity(float competence){    //sin probar

        return generator.nextFloat() * competence;
    }
    public static boolean discardElement(int usesLeft){
        
        if(usesLeft <= 0) return true;
        if(usesLeft >= MAX_USES) return false;
        return generator.nextFloat() < 1.0f - ((float) usesLeft / MAX_USES);         //Para la probabilidad inversamente proporcional, es decir si tiene todos los usos no descarta 
    }
    public static Directions nextStep(Directions preference, ArrayList<Directions> validMoves, float intelligence){     // metodo practica 4
        
        if(intelligence / MAX_INTELLIGENCE > generator.nextFloat()) return preference;                  
        int randomValidMoves = generator.nextInt(validMoves.size());                 // Si no pues calcula una pos random de validMoves
        return validMoves.get(randomValidMoves);
    }
}


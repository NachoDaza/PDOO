// clase que representa a los monsters del juego
package irrgarten;

class Monster extends LabyrinthCharacter {
    
    private static final int INITIAL_HEALTH = 5;              // atr. clase para inicializar INITIAL_HEALTH    
    
    public Monster(String name, float intelligence, float strength){      
        
        super(name, intelligence, strength, INITIAL_HEALTH); // delega en superclase abstracta
    } 
    @Override                                               // para sobrescribir el metodo abstracto
    public float attack(){
        
        return Dice.intensity(getStrength());               //Metodo publico que llama a un metodo de Dice (publico)
    }
    @Override                                               // para sobrescribir el metodo abstracto
    public boolean defend(float receivedAttack){            //Metodo que recibe un ataque en un monster si esta vivo, false si sobrevive
        
        boolean isDead = dead();
        if(!isDead){
            
            float defensiveEnergy = Dice.intensity(getIntelligence());
            if(defensiveEnergy < receivedAttack){
                
                gotWounded();
                isDead = dead();
            }
        }
        return isDead;
    }
}

# frozen_string_literal: true
# Clase que gestiona a los monsters

module Irrgarten

  class Monster < LabyrinthCharacter                                #Se declara como subclase
    public_class_method :new
    @@initial_health = 5                                            #Atributo de clase privado (constantes)
    def initialize(name, intelligence, strength)             #Constructor llamando al de la superclase
      super(name, intelligence, strength, @@initial_health)
    end
    def attack                                                      #Metodo que delega en Dice
      Dice.intensity(@strength)
    end
    def defend(received_attack)                                     #Metodo que defiende un monster si esta vivo
      is_dead = dead
      unless is_dead                                                #Es lo mismo que if !is_dead
        defensive_energy = Dice.intensity(@intelligence)
        if defensive_energy < received_attack
          got_wounded
          is_dead = dead
        end
      end
      is_dead
    end
  end
end


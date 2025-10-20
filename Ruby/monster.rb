# frozen_string_literal: true
# Clase que gestiona a los monsters

module Irrgarten

  class Monster
    @@initial_health = 5                                            #Atributo de clase privado (constantes)
    @@null = -1
    def initialize(name, intelligence, strength)             #Constructor
      @name = name
      @intelligence = intelligence.to_f
      @strength = strength.to_f
      @health = @@initial_health.to_f
      @row = @@null
      @col = @@null
    end
    def dead                                                        #Metodo que devuelve si el player esta muerto
      @health <= 0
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
    def set_pos(row, col)                                           #Metodo setter de fila y columna
      @row = row
      @col = col
    end
    def to_s                                                        #Redefinicion del metodo to_s
      "\nName: #{@name}, intelligence #{@intelligence}, strength #{@strength}, health #{@health}, pos(r-c) #{@row}-#{@col}"
    end
    private
    def got_wounded                                                 #Metodo privado segun diagrama que decrementa health
      @health -= 1
    end
  end
end


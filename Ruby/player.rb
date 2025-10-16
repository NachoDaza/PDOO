# frozen_string_literal: true
# Clase que gestiona instancias de Player

module Irrgarten
  class Player

    attr_reader :row, :col, :number                 #Getter para row, col y number
    @@max_weapons = 2                               #Atributos de clase privados (constantes)
    @@max_shields = 3
    @@initial_health = 10
    @@hits_2_lose = 3
    @@null = -1
    @@consecutive_hits_initial = 0
    @@initial_name = "Player #"
    def initialize(number, intelligence, strength)        #Constructor
      @name = @@initial_name + number
      @number = number
      @intelligence = intelligence.to_f
      @strength = strength.to_f
      @health = @@initial_health.to_f
      @row = @@null
      @col = @@null
      @consecutive_hits = @@consecutive_hits_initial
      @weapons = []
      @shields = []
    end
    def resurrect                                                 #Metodo que resucita al jugador
      @health = @@initial_health
      @consecutive_hits = @@consecutive_hits_initial
      @weapons.clear
      @shields.clear
    end
    def set_pos(row, col)                                         #Metodo setter de dos cosas a la vez (por separado podria ser attr_wr)
      @row = row
      @col = col
    end
    def dead                                                      #Metodo para ver si un jugador esta muerto
      @health <= 0
    end
    def move(direction, valid_moves)                              #Se hara mas adelante

    end
    def attack                                                    #Metodo para devolver suma de fuerza armas + fuerza jugador
      @strength + sum_weapons
    end
    def defend(received_attack)                                   #Metodo que delega en manage_hit
      manage_hit(received_attack)
    end
    def receive_reward                                            #Se hara mas adelante

    end
    def to_s                                                      #Metodo para mostrar objeto + info
      "\nName #{@name}, number #{@number}, intelligence #{@intelligence}, strength #{@strength}, health #{@health}, pos(r-c) #{@row}-#{@col}, consecutive hits #{@consecutive_hits}, weapons #{@weapons}, shields #{@shields}."
    end
    private                                                       #Metodos a partir de aqui privados
    def receive_weapon(w)                                         #Se hara mas adelante

    end
    def receive_shield(shield)                                    #Se hara mas adelante

    end
    def new_weapon                                                #Metodo para crear arma delegando en weapon
      Weapon.new(Dice.weapon_power, Dice.uses_left)
    end
    def new_shield                                                #Metodo para crear escudo delegando en shield
      Shield.new(Dice.shield_power, Dice.uses_left)
    end
    def sum_weapons                                               #Metodo que calcula la suma de la fuerza de las armas
      total_sum = 0.0
      @weapons.each do |weapon|
        total_sum += weapon.attack
      end
      total_sum
    end
    def sum_shields                                               #Metodo que calcula la suma de la fuerza de los escudos
      total_sum = 0.0
      @shields.each do |shield|
        total_sum += shield.protect
      end
      total_sum
    end
    def defensive_energy                                          #Metodo que devuelve la suma de los escudos + intelligence player
      sum_shields + @intelligence
    end
    def manage_hit(received_attack)                               #Se hara mas adelante

    end
    def reset_hits                                                #Metodo que resetea los hits consecutivos
      @consecutive_hits = @@consecutive_hits_initial
    end
    def got_wounded                                               #Metodo que decrementa health en 1
      @health -= 1
    end
    def inc_consecutive_hits                                      #Metodo que incrementa hits consecutivos en 1
      @consecutive_hits += 1
    end
  end
end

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
    def initialize(number, intelligence, strength)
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
    def resurrect
      @health = @@initial_health
      @consecutive_hits = @@consecutive_hits_initial
      @weapons.clear
      @shields.clear
    end
    def set_pos(row, col)
      @row = row
      @col = col
    end
    def dead
      @health <= 0
    end
    def move(direction, valid_moves)

    end
    def attack
      @strength + sum_weapons
    end
    def defend(received_attack)
      manage_hit(received_attack)
    end
    def receive_reward

    end
    def to_s
      "\nName #{@name}, number #{@number}, intelligence #{@intelligence}, strength #{@strength}, health #{@health}, pos(r-c) #{@row}-#{@col}, consecutive hits #{@consecutive_hits}, weapons #{@weapons}, shields #{@shields}."
    end
    private
    def receive_weapon(w)

    end
    def receive_shield(shield)

    end
    def new_weapon
      Weapon.new(Dice.weapon_power, Dice.uses_left)
    end
    def new_shield
      Shield.new(Dice.shield_power, Dice.uses_left)
    end
    def sum_weapons
      total_sum = 0.0
      @weapons.each do |weapon|
        total_sum += weapon.attack
      end
      total_sum
    end
    def sum_shields
      total_sum = 0.0
      @shields.each do |shield|
        total_sum += shield.protect
      end
      total_sum
    end
    def defensive_energy
      sum_shields + @intelligence
    end
    def manage_hit(received_attack)

    end
    def reset_hits
      @consecutive_hits = @@consecutive_hits_initial
    end
    def got_wounded
      @health -= 1
    end
    def inc_consecutive_hits
      @consecutive_hits += 1
    end
  end
end

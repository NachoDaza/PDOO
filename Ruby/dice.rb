# frozen_string_literal: true
# Clase que toma las decisiones que dependen del azar en el juego

module Irrgarten

  class Dice
    @@max_uses = 5                    # Atributos de clase privados
    @@max_intelligence = 10.0
    @@max_strength = 10.0
    @@resurrect_prob = 0.3
    @@weapons_reward = 2
    @@shields_reward = 3
    @@health_reward = 5
    @@max_attack = 3
    @@max_shield = 2
    @@generator = Random.new

    def self.random_pos(max)                    #genera un numero desde 0 hasta max-1
      @@generator.rand(0...max)                 # Excluye max al poner 3 puntos
    end
    def self.who_starts(nplayers)               # Este metodo, el anterior y el de intensity no estan probados
      @@generator.rand(0...nplayers)
    end
    def self.random_intelligence
      @@generator.rand * @@max_intelligence      # Genera de 0 hasta 1 (excluido) * @@MAX_INTELLIGENCE
    end
    def self.random_strength
      @@generator.rand * @@max_strength
    end
    def self.resurrect_player
      @@generator.rand < @@resurrect_prob
    end
    def self.weapons_reward
      @@generator.rand(0..@@weapons_reward)      # Genera un numero entre 0 y @@weapons_reward incluido (2 puntos)
    end
    def self.shields_reward
      @@generator.rand(0..@@shields_reward)
    end
    def self.health_reward
      @@generator.rand(0..@@health_reward)
    end
    def self.weapon_power
      @@generator.rand * @@max_attack
    end
    def self.shield_power
      @@generator.rand * @@max_shield
    end
    def self.uses_left
      @@generator.rand(0..@@max_uses)
    end
    def self.intensity(competence)
      @@generator.rand * competence
    end
    def self.discard_element(uses_left)             # Para que descarte con probabilidad inv. proporcional
      @@generator.rand >= uses_left.to_f / @@max_uses
    end
    def self.next_step(preference, valid_moves, intelligence)
      if intelligence/@@max_intelligence > @@generator.rand
        preference
      else valid_moves[@@generator.rand(valid_moves.size)]
      end
    end
  end
end
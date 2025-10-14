#Test de la practica 1

module Irrgarten

  require_relative 'directions'                       # Para incluir los modulos/clases
  require_relative 'orientation'
  require_relative 'game_character'
  require_relative 'dice'
  require_relative 'shield'
  require_relative 'weapon'
  class TestP1
    NORMAL_TESTS = 5                                  # Constantes para evitar numeros magicos en bucles
    PROB_TESTS = 100
    STATIC_USES = 4                                   # Constantes para probar los discard con numero de usos
    STATIC_USES_2 = 2
    def self.main
      puts "Orientation 1: #{Orientation::HORIZONTAL}"          # Test de enums
      puts "Orientation 2: #{Orientation::VERTICAL}"
      puts "Direction 1: #{Directions::LEFT}"
      puts "Direction 2: #{Directions::RIGHT}"
      puts "Direction 3: #{Directions::UP}"
      puts "Direction 4: #{Directions::DOWN}"
      puts "Game Character 1: #{GameCharacter::PLAYER}"
      puts "Game Character 2: #{GameCharacter::MONSTER}"
      weapon = Weapon.new(Dice.weapon_power, Dice.uses_left)      # Test de weapon y algunos metodos de Dice
      puts "Weapon: #{weapon}"
      puts "Weapon discard 1: #{weapon.discard}"
      puts "Weapon attack 1: #{weapon.attack}"
      puts "Weapon attack 2: #{weapon.attack}"
      puts "Weapon discard 2: #{weapon.discard}"
      puts "Final weapon status: #{weapon}"
      shield = Shield.new(Dice.shield_power, Dice.uses_left)      # Test de shield y algunos metodos de Dice
      puts "Shield: #{shield}"
      puts "Shield discard 1: #{shield.discard}"
      puts "Shield protect 1: #{shield.protect}"
      puts "Shield protect 2: #{shield.protect}"
      puts "Shield discard 2: #{shield.discard}"
      puts "Final shield status: #{shield}"
      NORMAL_TESTS.times do                                   # Tests de valores random de Dice, se hace NORMAL_TEST veces
        puts "Random Int. #{Dice.random_intelligence} Random St. #{Dice.random_strength}"
        puts "Weapon, Shield, Health Reward: #{Dice.weapons_reward}     #{Dice.shields_reward}     #{Dice.health_reward}"
      end
      resurrect_counter = 0
      discard_counter_1 = 0
      discard_counter_2 = 0
      PROB_TESTS.times do                                     # Test de probabilidades de Dice, se hace PROB_TEST veces
        if Dice.resurrect_player
          resurrect_counter +=1
        end
        if Dice.discard_element(STATIC_USES)
          discard_counter_1 +=1
        end
        if Dice.discard_element(STATIC_USES_2)
          discard_counter_2 +=1
        end
      end
      puts "Resurrect counter: #{resurrect_counter}"
      puts "Discard for #{STATIC_USES} uses in 100 times: #{discard_counter_1}"
      puts "Discard for #{STATIC_USES_2} uses in 100 times: #{discard_counter_2}"
    end
  end
  TestP1.main                                                 # Ejecuta el main
end


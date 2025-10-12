#Test de la practica 1

require_relative 'directions'
require_relative 'orientation'
require_relative 'game_character'
require_relative 'dice'
require_relative 'shield'
require_relative 'weapon'
class TestP1
  def self.main
    NORMAL_TESTS = 5
    PROB_TESTS = 100
    puts "Orientation 1: #{Orientation::HORIZONTAL}"
    puts "Orientation 2: #{Orientation::VERTICAL}"
    puts "Direction 1: #{Directions::LEFT}"
    puts "Direction 2: #{Directions::RIGHT}"
    puts "Direction 3: #{Directions::UP}"
    puts "Direction 4: #{Directions::DOWN}"
    puts "Game Character 1: #{GameCharacter::PLAYER}"
    puts "Game Character 2: #{GameCharacter::MONSTER}"
    weapon = Weapon.new(Dice.weapon_power, Dice.uses_left)
    puts "Weapon: #{weapon}"
    puts "Weapon discard 1: #{weapon.discard}"
    puts "Weapon attack 1: #{weapon.attack}"
    puts "Weapon attack 2: #{weapon.attack}"
    puts "Weapon discard 2: #{weapon.discard}"
    puts "Final weapon status: #{weapon}"
    shield = Shield.new(Dice.shield_power, Dice.uses_left)
    puts "Shield: #{shield}"
    puts "Shield discard 1: #{shield.discard}"
    puts "Shield protect 1: #{shield.protect}"
    puts "Shield protect 2: #{shield.protect}"
    puts "Shield discard 2: #{shield.discard}"
    puts "Final shield status: #{shield}"
    for i in 1..NORMAL_TESTS
      puts "Random Int. #{Dice.random_intelligence} Random St. #{Dice.random_strength}"
      puts "Weapon, Shield, Health Reward: #{Dice.weapons_reward}     #{Dice.shields_reward}     #{Dice.health_reward}"
    end
    resurrect_counter = 0
    for i in 1..PROB_TESTS
      if Dice.resurrect_player
        resurrect_counter++
      end
    end
    puts "Resurrect counter: #{resurrect_counter}"
  end
end
TestP1.main     #ejecuta el main 

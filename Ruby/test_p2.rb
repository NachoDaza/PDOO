# testp2.rb
# frozen_string_literal: true

require_relative 'game'       # Ajusta los nombres según tus archivos
require_relative 'labyrinth'
require_relative 'player'
require_relative 'monster'
require_relative 'dice'       # Necesario si tus clases usan Dice

include Irrgarten

# --- 1. Crear jugadores ---
puts "Creando jugadores..."
players = []
3.times do |i|
  player = Player.new(i.to_s, Dice.random_intelligence, Dice.random_strength)
  players << player
  puts player.to_s
end

# --- 2. Crear un laberinto ---
puts "\nCreando laberinto..."
labyrinth = Labyrinth.new(8, 8, 7, 7)
puts labyrinth.to_s

# --- 3. Agregar monstruos ---
puts "\nAgregando monstruos..."
monsters = []
3.times do |i|
  monster = Monster.new("Monster #{i}", Dice.random_intelligence, Dice.random_strength)
  monsters << monster
  row, col = labyrinth.send(:random_empty_pos)  # Usando método privado para prueba
  labyrinth.add_monster(row, col, monster)
  puts monster.to_s
end

# Mostrar laberinto actualizado
puts "\nLabyrinth después de agregar monstruos:"
puts labyrinth.to_s

# --- 4. Crear un juego ---
puts "\nCreando juego con 2 jugadores..."
game = Game.new(2)
puts "Estado del juego inicial:"
puts game.game_state.to_s rescue puts "GameState aún no implementado."

# --- 5. Probar métodos de jugador y monstruo ---
puts "\nProbando métodos de jugador y monstruo..."
player = players.first
monster = monsters.first

puts "Jugador ataca: #{player.attack}"
puts "Jugador defensa: #{player.defensive_energy}"
puts "¿Jugador muerto? #{player.dead}"
player.got_wounded rescue nil
puts "Jugador salud después de daño: #{player.instance_variable_get(:@health)}"

puts "Monstruo ataca: #{monster.attack}"
puts "¿Monstruo muerto? #{monster.dead}"
monster.send(:got_wounded)
puts "Monstruo salud después de daño: #{monster.instance_variable_get(:@health)}"

# testp2.rb
# frozen_string_literal: true

module Irrgarten

  require_relative 'game'                                                   #Incluir los archivos
  require_relative 'labyrinth'
  require_relative 'player'
  require_relative 'monster'
  require_relative 'dice'

  class TestP2
    NORMAL_CREATION = 3
    EXIT_ROW = 7
    EXIT_COL = 7
    N_ROWS = 8
    N_COLS = 8
    def self.main

      puts "\nCreating players..."                                          #Creo 3 jugadores y los muestro
      players = []
      NORMAL_CREATION.times do |i|
        player = Player.new(i.to_s, Dice.random_intelligence, Dice.random_strength)
        players.push(player)
        puts player.to_s
      end

      puts "\nCreating labyrinth..."                                        #Creo el laberinto y lo muestro
      labyrinth = Labyrinth.new(N_ROWS, N_COLS, EXIT_ROW, EXIT_COL)
      puts labyrinth.to_s
      puts "\nAdding monsters..."                                           #Agrego 3 monsters y muestro monsters
      monsters = []
      NORMAL_CREATION.times do |i|
        monster = Monster.new("Monster #{i}", Dice.random_intelligence, Dice.random_strength)
        monsters.push(monster)
        labyrinth.add_monster(Dice.random_pos(N_ROWS), Dice.random_pos(N_COLS), monster)
        puts monster.to_s

      end
      puts "\nLabyrinth after adding monsters:"                             #Muestro laberinto
      puts labyrinth.to_s
      puts "\nCreating 2 players game..."                                   #Creo un juego
      game = Game.new(2)
    end
  end
  TestP2.main                                                               #Ejecuta el main
end

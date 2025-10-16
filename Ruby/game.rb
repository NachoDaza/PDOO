# frozen_string_literal: true
# Clase para el juego

module Irrgarten
  class Game

    @@max_rounds = 10                                       #Atributos de clase privados (constantes)
    @@n_rows = 8                                            #Estas las he puesto yo
    @@n_cols = 8
    @@n_monsters = 8
    @@n_blocks = 16
    @@max_length = 3
    @@initial_name = "Monster #"

    def initialize(n_players)                         #Constructor
      @players = []
      n_players.times do |i|                                 #Bucle
        number = i.to_s
        player = Player.new(number, Dice.random_intelligence, Dice.random_strength)
        @players.push(player)                                #Inserta el player creado en @players
      end
      @current_player_index = Dice.who_starts(n_players)
      @current_player = @players[@current_player_index]
      @monsters = []
      @labyrinth = Labyrinth.new(@@n_rows, @@n_cols, Dice.random_pos(@@n_rows), Dice.random_pos(@@n_cols))
      @log = "\n"
      configure_labyrinth
      @labyrinth.spread_players(@players)
    end
    def finished                                              #Metodo que delega en dice para ver si hay winner
      @labyrinth.have_a_winner
    end
    def next_step(preferred_direction)                        #Se hace mas tarde

    end
    def game_state                                            #Crea un game state
      GameState.new(@labyrinth.to_s, @players.to_s, @monsters.to_s, @players.size, finished, @log)
    end
    private                                                   #A partir de aqui son privados
    def configure_labyrinth                                   #Configura el laberinto, la longitud conge la maxima de bloque
      @@n_monsters.times do |n|
        monster_name = @@initial_name + n.to_s
        @labyrinth.add_monster(Dice.random_pos(@@n_rows), Dice.random_pos(@@n_cols), Monster.new(monster_name, Dice.random_intelligence, Dice.random_strength))
      end
      @@n_blocks.times do |n|
        @labyrinth.add_block(:horizontal, Dice.random_pos(@@n_rows), Dice.random_pos(@@n_cols), @@max_length)
        @labyrinth.add_block(:vertical, Dice.random_pos(@@n_rows), Dice.random_pos(@@n_cols), @@max_length)
      end
    end
    def next_player                                             #Pasar de jugador
      @current_player_index = (@current_player_index += 1) % @players.size
      @current_player = @players[@current_player_index]
    end
    def actual_direction(preferred_direction)                   #Se hace despues

    end
    def combat(monster)                                         #Se hace despues

    end
    def manage_reward(winner)                                   #Se hace despues

    end
    def manage_resurrection                                     #Se hace despues

    end
    def log_player_won                                  #Indica que el jugador gano
      @log += "Player won\n"
    end
    def log_monster_won                                 #Indica que el monster gano
      @log += "Monster won\n"
    end
    def log_resurrected                                 #Indica resurreccion del jugador
      @log += "Player resurrected\n"
    end
    def log_player_skip_turn                            #Indica turno perdido por muerte
      @log += "Player dead, lose turn\n"
    end
    def log_player_no_orders                            #Indica jugador no siguio ordenes (no pudo)
      @log += "Player did not follow orders\n"
    end
    def log_no_monster                                  #Indica movimiento a celda vacia o fallido
      @log += "Player moved to an empty cell or could not move\n"
    end
    def log_rounds(rounds, max)                         #Indica se han completado n rondas del combate
      @log += "Completed #{rounds}/#{max} combat rounds\n"
    end
  end
end


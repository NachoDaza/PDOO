# frozen_string_literal: true
# Clase para el juego
module Irrgarten
  require_relative 'orientation'
  require_relative 'game_state'
  require_relative 'game_character'
  require_relative 'player'
  require_relative 'monster'
  class Game

    @@max_rounds = 10                                       #Atributos de clase privados (constantes)
    @@n_rows = 8                                            #Estas las he puesto yo
    @@n_cols = 8
    @@n_monsters = 8
    @@n_blocks = 5
    @@max_length = 3
    @@initial_name = "Monster #"

    def initialize(n_players, debug)                         #Constructor
      
      if !debug
        @players = []
        n_players.times do |i|                                 #Bucle
          number = i.to_s
          player = Irrgarten::Player.new(number, Dice.random_intelligence, Dice.random_strength)
          @players.push(player)                                #Inserta el player creado en @players
        end
        @current_player_index = Dice.who_starts(n_players)
        @current_player = @players[@current_player_index]
        @monsters = []
        @labyrinth = Labyrinth.new(@@n_rows, @@n_cols, Dice.random_pos(@@n_rows), Dice.random_pos(@@n_cols))
        @log = "\n"
        configure_labyrinth
        @labyrinth.spread_players(@players)
      else                                                  #Aqui se pondria lo que no es aleatorio

        configure_labyrinth_debug
      end
    end
    def finished                                              #Metodo que delega en dice para ver si hay winner
      @labyrinth.have_a_winner
    end
    def next_step(preferred_direction)                        #Metodo para avanzar jugador, devuelve false si no ha acabado el juego
      @log = ""                                               #Se resetea el mensaje
      dead = @current_player.dead
      if !dead
        direction = actual_direction(preferred_direction)     #Direccion a seguir
        if direction != preferred_direction
          log_player_no_orders                                #Si no es la dada se informa
        end
        monster = @labyrinth.put_player(direction,@current_player)      #Avanza el player
        if monster == nil                                               #Si no hay monster..
          log_no_monster
        else
          winner = combat(monster)                                      #Si hay monster hay combate
          manage_reward(winner)                                         #Reward post combate
        end
      else                                                              #Si player esta muerto se procede con inento de resurreccion
        manage_resurrection
      end
      unless finished                                                   #Si no hay winner se sigue el juego
        next_player
      end
      finished
    end
    def game_state                                            #Crea un game state
      players_str = ""                                        #Para que se haga bien el string de players
      @players.each do |player|
        players_str += player.to_s + "\n"
      end
      monsters_str = ""
      @monsters.each do |monster|
        monsters_str += monster.to_s + "\n"
      end
      GameState.new(@labyrinth.to_s, players_str, monsters_str, @players.index(@current_player), finished, @log)
    end
    private                                                   #A partir de aqui son privados
    def configure_labyrinth                                   #Configura el laberinto, la longitud conge la maxima de bloque
      @@n_monsters.times do |n|
        monster_name = @@initial_name + n.to_s
        monster = Monster.new(monster_name, Dice.random_intelligence, Dice.random_strength)
        @labyrinth.add_monster(Dice.random_pos(@@n_rows), Dice.random_pos(@@n_cols), monster)
        @monsters.push(monster)
      end
      @@n_blocks.times do |n|
        @labyrinth.add_block(Irrgarten::Orientation::HORIZONTAL, Dice.random_pos(@@n_rows), Dice.random_pos(@@n_cols), @@max_length)
        @labyrinth.add_block(Irrgarten::Orientation::VERTICAL, Dice.random_pos(@@n_rows), Dice.random_pos(@@n_cols), @@max_length)
      end
    end
    def configure_labyrinth_debug
      @players = []
      player1 = Player.new('1', 5.0, 7.0)
      player2 = Player.new('2', 6.0, 6.5)
      @players << player1
      @players << player2
    
      @monsters = []
      monster1 = Monster.new("Goblin", 3.0, 4.0)
      monster2 = Monster.new("Orc", 5.0, 5.5)
      @monsters << monster1
      @monsters << monster2
    
      @labyrinth = Labyrinth.new(5, 5, 4, 4) # 5x5 con salida en (4,4)
    
      @labyrinth.spread_players(@players)
    
      @labyrinth.add_monster(2, 2, monster1)
      @labyrinth.add_monster(3, 1, monster2)
    
      @labyrinth.add_block(:horizontal, 1, 2, 2) # fila 1, columnas 2-3
      @labyrinth.add_block(:vertical, 2, 4, 2)   # columna 4, filas 2-3
    
      @current_player_index = 0
      @current_player = @players[@current_player_index]
    
      @log = ""
    end
    def next_player                                             #Pasar de jugador
      @current_player_index = (@current_player_index + 1) % @players.size
      @current_player = @players[@current_player_index]
    end
    def actual_direction(preferred_direction)                   #Metodo que a partir de la direccion preferida da la direccion a seguir al jugador
      current_row = @current_player.row
      current_col = @current_player.col
      valid_moves = @labyrinth.valid_moves(current_row, current_col)
      @current_player.move(preferred_direction, valid_moves)
    end
    def combat(monster)                                         #Combate entre monster y jugador (empieza player)
      rounds = 0
      winner = Irrgarten::GameCharacter::PLAYER                 #Predispone winner player
      player_attack = @current_player.attack                    #Obtiene player attack
      lose = monster.defend(player_attack)                      #Devuelve false y actualiza salud monster si se puede defender
      while !lose && rounds < @@max_rounds                      #Mientras ninguno muera...
        winner = Irrgarten::GameCharacter::MONSTER              #Ahora ataca monster
        rounds +=1
        monster_attack = monster.attack
        lose = @current_player.defend(monster_attack)
        unless lose                                             #Si player sobrevive ataca el ahora
          player_attack = @current_player.attack
          winner = Irrgarten::GameCharacter::PLAYER
          lose = monster.defend(player_attack)
        end
      end
      log_rounds(rounds,@@max_rounds)
      winner
    end
    def manage_reward(winner)                                   #Metodo que controla el recibir recompensa y carga mensajes post combate
      if winner == Irrgarten::GameCharacter::PLAYER
        @current_player.receive_reward
        log_player_won
      else
        log_monster_won
      end
    end
    def manage_resurrection                                     #Metodo para ver si un jugador resucita
      if Dice.resurrect_player
        new_player_state = @current_player.class.new(@current_player.number, @current_player.intelligence, @current_player.strength)
        new_player_state.copy_player(@current_player)
        @current_player = new_player_state
        @labyrinth.place_character(@current_player)
        log_resurrected
      else
        log_player_skip_turn
      end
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


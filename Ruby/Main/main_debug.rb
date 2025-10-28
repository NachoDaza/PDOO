# frozen_string_literal: true
module Irrgarten
  require_relative '../game'
  require_relative '../player'
  require_relative '../UI/text_ui'
  require_relative '../control/controller'
  require_relative '../dice'
  require_relative '../labyrinth'
  require_relative '../monster'

  class Main
    include Irrgarten::UI
    def self.main
      puts "\nStarting deterministic game..."
      view = TextUI.new
      game = Game.new(2, true) # debug = true -> usa configure_labyrinth_debug
      
      # Secuencia predefinida de movimientos
      moves_player1 = [:right, :down, :down, :right, :right]
      moves_player2 = [:down, :right, :down, :right, :down]
      
      turn = 0
      max_turns = moves_player1.length
      while !game.finished && turn < max_turns

        game.next_step(moves_player1[turn])
        view.show_game(game.game_state)
        break if game.finished
        game.next_step(moves_player2[turn])
        view.show_game(game.game_state)
      
        turn += 1
      end
      
      if game.finished
        puts "\nGame finished! We have a winner!"
      else
        puts "\nGame finished! No winner reached the exit."
      end
    end
  end
  Main.main
end


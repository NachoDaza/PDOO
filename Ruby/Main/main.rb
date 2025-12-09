# frozen_string_literal: true
module Irrgarten
  require_relative '../combat_element'
  require_relative '../game_character'
  require_relative '../player'
  require_relative '../monster'
  require_relative '../dice'
  require_relative '../labyrinth'
  require_relative '../game'
  require_relative '../UI/text_ui'
  require_relative '../control/controller'

  class Main
    N_PLAYERS = 2
    include Irrgarten::UI
    include Irrgarten::Control
    def self.main
      puts "\nStarting the game..."
      view = TextUI.new
      debug = false
      game = Game.new(N_PLAYERS, debug)
      controller = Controller.new(game, view)
      controller.play
    end
  end
  Main.main               #PARA EJECUTAR VOY A WSL, CARPETA DEL MAIN Y PONGO ruby main.rb
end


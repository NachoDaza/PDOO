#Esta clase permitie, de forma muy sencilla, almacenar una representación del estado completo del juego
# Clase que devuelve un estado completo del juego

module Irrgarten

  class GameState
    attr_reader :labyrinth, :players, :monsters, :current_player, :winner, :log     # Getters en Ruby
    def initialize(labyrinth, players, monsters, current_player, winner, log)
      @labyrinth = labyrinth
      @players = players
      @monsters = monsters
      @current_player = current_player
      @winner = winner
      @log = log
    end
  end
end


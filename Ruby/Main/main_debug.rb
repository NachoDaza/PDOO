puts "\nStarting deterministic game..."
view = TextUI.new
game = Game.new(2, true) # debug = true -> usa configure_labyrinth_debug

# Secuencia predefinida de movimientos
moves_player1 = [:right, :down, :down, :right, :right]
moves_player2 = [:down, :right, :down, :right, :down]

turn = 0
while !game.finished? && turn < moves_player1.length
  # Turno jugador 1
  game.current_player_index = 0
  game.current_player = game.players[0]
  game.next_step(moves_player1[turn])
  view.show_game(game.get_game_state)

  # Turno jugador 2
  game.current_player_index = 1
  game.current_player = game.players[1]
  game.next_step(moves_player2[turn])
  view.show_game(game.get_game_state)

  turn += 1
end

if game.finished?
  puts "\nGame finished! We have a winner!"
else
  puts "\nGame finished! No winner reached the exit."
end

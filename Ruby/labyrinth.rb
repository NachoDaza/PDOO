# frozen_string_literal: true
#Clase para la instancia laberinto

module Irrgarten
  class Labyrinth

    @@block_char = 'X'                                                        #Atributos privados de clase (constantes)
    @@empty_char = '-'
    @@monster_char = 'M'
    @@combat_char = 'C'
    @@exit_char = 'E'
    @@row = 0
    @@col = 1
    @@put_player_old = -1

    def initialize(n_rows, n_cols, exit_row, exit_col)                 #Constructor
      @n_rows = n_rows
      @n_cols = n_cols
      @exit_row = exit_row
      @exit_col = exit_col
      @monsters = Array.new(@n_rows) {Array.new(@n_cols)}                     #Inicializar las matrices como arrays de arrays
      @players = Array.new(@n_rows) {Array.new(@n_cols)}
      @labyrinth = Array.new(@n_rows) {Array.new(@n_cols, @@empty_char)}      #Inserta ya el empty_char
      @labyrinth[@exit_row][@exit_col] = @@exit_char                          #Inserta la salida
    end
    def spread_players(players)                                               #Recorre players y pone 2d
      players.each do |player|
        pos = random_empty_pos
        put_player_2d(@@put_player_old, @@put_player_old, pos[@@row], pos[@@col], player)
      end
    end
    def have_a_winner                                                         #Metodo para ver si hay winner
      @players[@exit_row][@exit_col] != nil                                  #Como null en java es nill en ruby
    end
    def to_s                                                                  #Para mostrar por pantalla el labyrinth
      visual_labyrinth = "\n"
      @labyrinth.each do |row|                                   #Para todas las row... hacer
        row.each do |cell|                                                    #Para todas las col de las row hacer cell
          visual_labyrinth += cell.to_s
        end
        visual_labyrinth += "\n"
      end
      visual_labyrinth                                                        #Return
    end
    def add_monster(row, col, monster)                                        #Metodo para agregar monster si pos esta empty
      if empty_pos(row,col)
        set(row,col,@@monster_char)                                           #Agrega char_monster en labyrinth, monster en su matriz
        @monsters[row][col] = monster                                         #y setea al monster su posicion con set_pos
        monster.set_pos(row, col)
      end
    end
    def put_player(direction, player)                                         #Metodo que mueve al jugador y devuelve monster
      old_row = player.row
      old_col = player.col
      new_pos = dir_2_pos(old_row, old_col, direction)
      put_player_2d(old_row, old_col, new_pos[@@row], new_pos[@@col], player)
    end
    def add_block(orientation, start_row, start_col, length)                  #Agrega bloque al laberinto
      inc_row = 0
      inc_col = 0
      if orientation == Irrgarten::Orientation::VERTICAL
        inc_row = 1
      else
        inc_col = 1
      end
      row = start_row
      col = start_col
      while pos_ok(row,col) && empty_pos(row,col) && length > 0
        set(row,col,@@block_char)
        length -=1
        row +=inc_row
        col +=inc_col
      end
    end
    def valid_moves(row,col)                                                  #Devuelve array con direcciones validas
      output = []
      if can_step_on(row+1, col)
        output.push(Directions::DOWN)
      end
      if can_step_on(row-1, col)
        output.push(Directions::UP)
      end
      if can_step_on(row, col+1)
        output.push(Directions::RIGHT)
      end
      if can_step_on(row, col-1)
        output.push(Directions::LEFT)
      end
      output
    end
    def place_character(character)
      row = character.row
      col = character.col
      @players[row][col] = character
    end
    private                                                                   #Ahora son metodos privados
    def set(row,col,c)                                                        #Lo he hecho yo porque salia en UML
      if pos_ok(row,col)
        @labyrinth[row][col] = c
      end
    end
    def pos_ok(row, col)                                                      #Comprobar si la casiila esta dentro de limites
      row>=0 && row<@n_rows && col>=0 && col<@n_cols
    end
    def empty_pos(row, col)                                                   #Comprobar si limites + vacio
      pos_ok(row,col) && @labyrinth[row][col] == @@empty_char
    end
    def monster_pos(row,col)                                                  #Comprobar si limites + monster
      pos_ok(row,col) && @labyrinth[row][col] == @@monster_char
    end
    def exit_pos(row,col)                                                     #Comprobar si limites + exit
      pos_ok(row,col) && @labyrinth[row][col] == @@exit_char
    end
    def combat_pos(row,col)                                                   #Comprobar si limites + combat
      pos_ok(row,col) && @labyrinth[row][col] == @@combat_char
    end
    def can_step_on(row,col)                                                  #Comprobar si proxima casilla es monster, exit o empty
      empty_pos(row,col) || monster_pos(row,col) || exit_pos(row,col)
    end
    def update_old_pos(row,col)                                               #Metodo para actualizar casilla tras paso jugador
      if combat_pos(row,col)
        if @monsters[row][col] == nil
          set(row,col,@@empty_char)
        else
          set(row,col,@@monster_char)
        end
      else
        set(row,col,@@empty_char)
      end
    end
    def dir_2_pos(row, col, direction)                                        #Devuelve siguiente pos dada una direccion y una pos
      if direction == :down
        [row + 1, col]
      elsif direction == :up
        [row - 1, col]
      elsif direction == :left
        [row, col - 1]
      elsif direction == :right
        [row, col + 1]
      else
        [row,col]
      end
    end
    def random_empty_pos                                                        #Devuelve una empty pos del labyrinth delegando en Dice
      row = nil
      col = nil
      loop do                                                                   #Genera hasta que esta empty
        row = Dice.random_pos(@n_rows)
        col = Dice.random_pos(@n_cols)
        break if empty_pos(row,col)
      end
      [row,col]
    end
    def put_player_2d(old_row, old_col, row, col, player)                       #Mueve el jugador en @players matriz y actualiza @labyrinth matriz
      output = nil
      if can_step_on(row, col)
        if pos_ok(old_row,old_col)
          p = @players[old_row][old_col]
          if p == player
            update_old_pos(old_row,old_col)
            @players[old_row][old_col] = nil
          end
        end
        if monster_pos(row,col)
          set(row,col,@@combat_char)
          output = @monsters[row][col]
        else
          number = player.number
          set(row,col,number)
        end
        @players[row][col] = player
        player.set_pos(row,col)
      end
      output
    end
  end
end

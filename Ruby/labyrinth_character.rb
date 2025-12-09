# frozen_string_literal: true
# clase que generaliza a monster y player, tiene metodos que simulan metodos abstractos (no existen en ruby)

module Irrgarten

  class LabyrinthCharacter
    protected
    attr_reader :intelligence, :strength, :health, :name
    attr_writer :health
    public
    attr_reader :row, :col
    @@null = -1                                     # atributo de clase
    def initialize(name, intelligence, strength, health)
      @name = name
      @intelligence = intelligence.to_f
      @strength = strength.to_f
      @health = health.to_f
      @row = @@null
      @col = @@null
    end
    def copy_character(other)
      @name = other.name
      @intelligence = other.intelligence
      @strength = other.strength
      @health = other.health
      @row = other.row
      @col = other.col
    end
    #private_class_method :new                       # poner private el new y asi no se crean instancias, solo en subclases
    def dead
      @health <= 0                                  # devuelve true si el monster esta muerto
    end
    def set_pos(row, col)                           # setter para ambos
      @row = row
      @col = col
    end
    def to_s
      "#{@name}    #{@intelligence}     #{@strength}        #{@health}     #{@row}-#{@col}"        #to_s
    end
    def attack

    end
    def defend

    end
    protected
    def got_wounded                                 # decrementa health
      @health -= 1
    end
  end
end

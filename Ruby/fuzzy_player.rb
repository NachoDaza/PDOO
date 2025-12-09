# frozen_string_literal: true
# clase que es subclase de player

module Irrgarten

  class FuzzyPlayer < Player

    def initialize(other)
      copy_player(other)
    end
    def move(direction, valid_moves)
      base = super(direction, valid_moves)
      Dice.next_step(base, valid_moves, @intelligence)
    end
    def attack
      sum_weapons + Dice.intensity(@strength)
    end
    def defend(received_attack)
      defense = sum_shields + Dice.intensity(@intelligence)
      if defense < received_attack
        got_wounded
        inc_consecutive_hits
      else
        reset_hits
      end
      @consecutive_hits == @@hits_2_lose || dead
    end
    def to_s
      "Fuzzy #{super}"
    end
  end
end

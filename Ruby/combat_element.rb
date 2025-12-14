# frozen_string_literal: true
# Clase que generaliza a shield y weapon. No es clase abstracta, no existe en ruby

module Irrgarten

  class CombatElement                         #superclase
    private_class_method :new
    def initialize(effect, uses)       #constructor
      @effect = effect.to_f
      @uses = uses.to_i
    end
    def discard
      Dice.discard_element(@uses)
    end
    def to_s
      "[#{@effect}, #{@uses}]"
    end
    protected
    def produce_effect                        #metodos comunes a shield y weapon
      if @uses > 0
        @uses -= 1
        @effect
      else
        0.0
      end
    end
  end
end

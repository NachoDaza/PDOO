# frozen_string_literal: true
# Clase que representa las armas que utiliza el jugador durante los combates

module Irrgarten

  class Weapon
    def initialize(power, uses)
      @power = power.to_f         # Atributos de instancia (por defecto privados)
      @uses = uses
    end
    def attack                    # Metodo de instancia publico que devuelve un float
      if @uses > 0
        @uses -=1
        @power
        else 0.0
      end
    end
    def to_s                       # Metodo publico que devuelve string
      "W[#{@power}, #{@uses}]"
    end
    def discard                    # Metodo publico que usa la clase Dice para descartar y devuelve un bool
      Dice.discard_element(@uses)
    end
  end
end


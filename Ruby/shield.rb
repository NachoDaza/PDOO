# frozen_string_literal: true
# Clase que representa las armas que utiliza el jugador durante los combates

module Irrgarten

  class Shield < CombatElement
    public_class_method :new
    def initialize(protection, uses)
      super(protection, uses)               # llama al constructor de la superclase
    end
    def protect                             # delega en metodo de superclase
      produce_effect
    end
    def to_s                                # delega en metodo de superclase y amplia
      "\nS#{super}"
    end
  end
end

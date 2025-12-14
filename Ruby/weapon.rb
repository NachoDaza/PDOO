# frozen_string_literal: true
# Clase que representa las armas que utiliza el jugador durante los combates

module Irrgarten

  require_relative 'combat_element'
  class Weapon < CombatElement    # se declara como subclase
    public_class_method :new
    def initialize(power, uses)
      super(power, uses)          # super llama al constructor de combatelement
    end
    def attack                    # llama al metodo de combatelement
      produce_effect
    end
    def to_s                       # sobrescribe y suma al metodo de combatelement
      "\nW#{super}"
    end
  end
end


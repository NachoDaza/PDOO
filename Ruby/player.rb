# frozen_string_literal: true
# Clase que gestiona instancias de Player

module Irrgarten
  require_relative 'weapon'
  require_relative 'shield'
  class Player

    attr_reader :row, :col, :number                 #Getter para row, col y number
    @@max_weapons = 2                               #Atributos de clase privados (constantes)
    @@max_shields = 3
    @@initial_health = 10
    @@hits_2_lose = 3
    @@null = -1
    @@consecutive_hits_initial = 0
    @@initial_name = "Player #"
    def initialize(number, intelligence, strength)        #Constructor
      @name = @@initial_name + number
      @number = number
      @intelligence = intelligence.to_f
      @strength = strength.to_f
      @health = @@initial_health.to_f
      @row = @@null
      @col = @@null
      @consecutive_hits = @@consecutive_hits_initial
      @weapons = []
      @shields = []
    end
    def resurrect                                                 #Metodo que resucita al jugador
      @health = @@initial_health
      @consecutive_hits = @@consecutive_hits_initial
      @weapons.clear
      @shields.clear
    end
    def set_pos(row, col)                                         #Metodo setter de dos cosas a la vez (por separado podria ser attr_wr)
      @row = row
      @col = col
    end
    def dead                                                      #Metodo para ver si un jugador esta muerto
      @health <= 0
    end
    def move(direction, valid_moves)                              #Asigna una direccion valida si la que dio el jugador no es valida
      if !valid_moves.include?(direction) && !valid_moves.empty?
        direction = valid_moves[0]
      end
      direction
    end
    def attack                                                    #Metodo para devolver suma de fuerza armas + fuerza jugador
      @strength + sum_weapons
    end
    def defend(received_attack)                                   #Metodo que delega en manage_hit
      manage_hit(received_attack)
    end
    def receive_reward                                            #Metodo que recibe rewards basado en Dice
      w_reward = Dice.weapons_reward
      s_reward = Dice.shields_reward
      (1..w_reward).each do
        wnew = new_weapon
        receive_weapon(wnew)
      end
      (1..s_reward).each do
        snew = new_shield
        receive_shield(snew)
      end
      extra_health = Dice.health_reward
      @health += extra_health
    end
    def to_s                                                      #Metodo para mostrar objeto + info
      weapons_text = ""
      @weapons.each do |w|
        weapons_text += "#{w.to_s}, "
      end
      shields_text = ""
      @shields.each do |s|
        shields_text += "#{s.to_s}, "
      end

      "#{@name}   #{@number}     #{@intelligence}   #{@strength}    #{@health}    #{@row}-#{@col}       #{@consecutive_hits}        #{weapons_text}        #{shields_text}"
    end
    private                                                       #Metodos a partir de aqui privados
    def receive_weapon(w)                                         #Metodo que agrega un arma y quizas quita alguna
      @weapons.delete_if do |weapon|                         #Recorre y elimina los que salgan true
        weapon.discard
      end
      if @weapons.size < @@max_weapons                             #Si no esta lleno mete la nueva arma
        @weapons.push(w)
      end
    end
    def receive_shield(s)                                          #Metodo que agrega un escudo y quizas quita alguno
      @shields.delete_if do |shield|
        shield.discard
      end
      if @shields.size < @@max_shields
        @shields.push(s)
      end
    end
    def new_weapon                                                #Metodo para crear arma delegando en weapon
      Weapon.new(Dice.weapon_power, Dice.uses_left)
    end
    def new_shield                                                #Metodo para crear escudo delegando en shield
      Shield.new(Dice.shield_power, Dice.uses_left)
    end
    def sum_weapons                                               #Metodo que calcula la suma de la fuerza de las armas
      total_sum = 0.0
      @weapons.each do |weapon|
        total_sum += weapon.attack
      end
      total_sum
    end
    def sum_shields                                               #Metodo que calcula la suma de la fuerza de los escudos
      total_sum = 0.0
      @shields.each do |shield|
        total_sum += shield.protect
      end
      total_sum
    end
    def defensive_energy                                          #Metodo que devuelve la suma de los escudos + intelligence player
      sum_shields + @intelligence
    end
    def manage_hit(received_attack)                               #Metodo para cuando se recive ataque
      defense = defensive_energy
      if defense < received_attack                                #Si supera la defensa se recive dmg y aumentan hits consecutivos
        got_wounded
        inc_consecutive_hits
      else                                                        #Si no se supera defensa se resetean hits consecutivos
        reset_hits
      end
      if @consecutive_hits == @@hits_2_lose || dead               #Si esta muerto el player o se supera max hits consecutivos...
        reset_hits
        return true
      end
      false
    end
    def reset_hits                                                #Metodo que resetea los hits consecutivos
      @consecutive_hits = @@consecutive_hits_initial
    end
    def got_wounded                                               #Metodo que decrementa health en 1
      @health -= 1
    end
    def inc_consecutive_hits                                      #Metodo que incrementa hits consecutivos en 1
      @consecutive_hits += 1
    end
  end
end

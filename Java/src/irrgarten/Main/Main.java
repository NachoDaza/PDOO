
package irrgarten.Main;

import irrgarten.*;
import irrgarten.UI.InterfazUsuario;
import irrgarten.control.Controller;

public class Main {
        
    private static final int N_PLAYERS = 2;

    public static void main(String[] args) {
        
        System.out.println("\nStarting the game...");
        
        boolean debug = false;
        
        InterfazUsuario view = new InterfazUsuario();       // crear interfaz grafica
        Game game = new Game(N_PLAYERS, debug);
        Controller controller = new Controller(game, view);
        
        //--------------------------------------------
       
        controller.play();
    }
}

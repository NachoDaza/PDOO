
package irrgarten.Main;

import irrgarten.*;
import irrgarten.UI.InterfazUsuario;                // si se quiere usar el graph ui
import irrgarten.control.Controller;              
// import irrgarten.UI.TextUI;                      // si se quiere usar el textui

public class Main {
        
    private static final int N_PLAYERS = 2;

    public static void main(String[] args) {
        
        System.out.println("\nStarting the game...");
        
        boolean debug = false;
        
        InterfazUsuario view = new InterfazUsuario();       // crear interfaz grafica
        // TextUI view = new TextUI();                      // crear interfaz texto
        Game game = new Game(N_PLAYERS, debug);
        Controller controller = new Controller(game, view);
        
        //--------------------------------------------
       
        controller.play();
    }
}

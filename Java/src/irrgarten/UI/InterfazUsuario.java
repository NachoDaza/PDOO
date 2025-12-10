
package irrgarten.UI;

import irrgarten.Directions;
import irrgarten.GameState;
import javax.swing.*;

public class InterfazUsuario extends JFrame implements UI {
    
    private javax.swing.JTextArea taLabyrinth;      // usa JTextArea para mostrar estas cosas
    private javax.swing.JTextArea taPlayers;        // JTextArea son areas de texto grandes con multiples lineas
    private javax.swing.JTextArea taMonsters;
    private javax.swing.JTextArea taLog;
    
    private javax.swing.JLabel lblCurrentPlayer;    // usa JLabel para mostrar estas cosas
    private javax.swing.JLabel lblWinner;           // JLabel son etiquetas para mostrar informacion simple (jugador actual, winner)
    
    private Cursors cursors;

    public InterfazUsuario() {
       
        initComponentsManual();
        cursors = new Cursors(this,true);
        setVisible(true);                           // pide el guion que se aniada
    }
    
    @Override
    public void showGame(GameState gameState){          // actualiza la ventana grafica
        
        taLabyrinth.setText(gameState.getLabyrinth());  // areas de texto
        taPlayers.setText(gameState.getPlayers());
        taMonsters.setText(gameState.getMonsters());
        taLog.setText(gameState.getLog());

        lblCurrentPlayer.setText("Current Player: " + gameState.getCurrentPlayer());    // mostrar jugador actual
        lblWinner.setText("Winner: " + (gameState.getWinner() ? "Yes" : "No"));         // mostrar si hay ya winner

        repaint();                                                                      // para actualizar la ventana
    }
    
    @Override
    public Directions nextMove(){
        
        return cursors.getDirection();                              // delega en el cuadro de dialogo la comunicacion con user
    }
    
     private void initComponentsManual() {
         
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);    // cerrar app al cerrar ventana
        setSize(750, 700);                                         // tamanio ventana principal
        setLayout(null);                                            // Layout absoluto, poner componentes con coordenadas absolutas

        taLabyrinth = new JTextArea();                              // creamos JTextArea para mostrar laberinto
        taLabyrinth.setEditable(false);                             // el usuario solo puede ver, no modificar contenido
        taLabyrinth.setBounds(125, 20, 400, 150);                    // posicion 20, 20 y ancho 750 y alto 200
        add(taLabyrinth);                                           // aniadir componente al JFrame

        taPlayers = new JTextArea();                                // idem para jugadores
        taPlayers.setEditable(false);
        taPlayers.setBounds(20, 190, 700, 150);
        taPlayers.setLineWrap(true);                                // Habilita el salto automático de línea
        taPlayers.setWrapStyleWord(true);
        add(taPlayers);

        taMonsters = new JTextArea();                               // idem para monstruos
        taMonsters.setEditable(false);
        taMonsters.setBounds(20, 360, 700, 150);
        add(taMonsters);

        taLog = new JTextArea();                                    // idem para logs (mensajes)
        taLog.setEditable(false);
        taLog.setBounds(20, 530, 700, 50);
        add(taLog);

        lblCurrentPlayer = new JLabel("Current Player: ");          // Creamos JLabel para current player
        lblCurrentPlayer.setBounds(20, 620, 300, 20);               // posicion y tamanio ventana
        add(lblCurrentPlayer);                                      // aniadir componente al JFrame

        lblWinner = new JLabel("Winner: ");                         // idem para Winner
        lblWinner.setBounds(350, 620, 300, 20);
        add(lblWinner);
    }

    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}

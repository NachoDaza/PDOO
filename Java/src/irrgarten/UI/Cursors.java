
package irrgarten.UI;

import irrgarten.Directions;
import javax.swing.*;

public class Cursors extends JDialog {

    private Directions direction;                               // direccion elegida por el jugador
    
    public Cursors(JFrame parent, boolean modal) {
        
        super(parent, modal);                                   // llama al constructor de JDialog
        setTitle("Choose Direction");
        setSize(300, 200);
        
        int parentX = parent.getX();                            // ponerlo en la esquina superior derecha de la otra ventana
        int parentY = parent.getY();
        int parentWidth = parent.getWidth();
        setLocation(parentX + parentWidth, parentY);
        
        setLayout(null);

        // Botón UP
        JButton btnUp = new JButton("UP");
        btnUp.setBounds(100, 20, 80, 30);
        btnUp.addActionListener(e -> {
            direction = Directions.UP;
            dispose(); // cerrar el diálogo
        });
        add(btnUp);

        // Botón DOWN
        JButton btnDown = new JButton("DOWN");
        btnDown.setBounds(100, 120, 80, 30);
        btnDown.addActionListener(e -> {
            direction = Directions.DOWN;
            dispose();
        });
        add(btnDown);

        // Botón LEFT
        JButton btnLeft = new JButton("LEFT");
        btnLeft.setBounds(20, 70, 80, 30);
        btnLeft.addActionListener(e -> {
            direction = Directions.LEFT;
            dispose();
        });
        add(btnLeft);

        // Botón RIGHT
        JButton btnRight = new JButton("RIGHT");
        btnRight.setBounds(180, 70, 80, 30);
        btnRight.addActionListener(e -> {
            direction = Directions.RIGHT;
            dispose();
        });
        add(btnRight);
    }
    
    public Directions getDirection() {              // metodo getter para Direccion y muestra el dialogo
        
        setVisible(true);                           // bloquea hasta que jugador pulsa boton
        return direction;                           // devuelve la dirección elegida
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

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

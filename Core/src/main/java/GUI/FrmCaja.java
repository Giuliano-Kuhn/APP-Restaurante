package GUI;

import Logica.Item;
import Logica.MEMO;
import Logica.Mesa;
import Logica.Orden;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JDialog;


public class FrmCaja extends javax.swing.JFrame {

    private javax.swing.JPanel panelMesas;
    
    
    public FrmCaja() {
        initComponents();
        MEMO.frmcaja = this;
        panelMesas = new javax.swing.JPanel();
        panelMesas.setLayout(new java.awt.GridLayout(0, 4, 10, 10));

        Mesas.setViewportView(panelMesas);

        //cargarMesas();
    }
    
    public void cargarMesas(List<Mesa> mesas) {

        panelMesas.removeAll();

        for (int i = 0; i < MEMO.Mesas.size(); i++) {
            final int indiceMesa = i;
            JButton btnMesa = new JButton("Mesa " + (i + 1));
            btnMesa.addActionListener(e -> {

            //Mesa mesa = MEMO.Mesas.get(indiceMesa);

            JDialog dialog = new JDialog(this, "Resumen de Mesa", true);

            dialog.setContentPane(new Resumen_Mesa(MEMO.Mesas.get(indiceMesa), this));
            dialog.setSize(700, 500);
            dialog.setLocationRelativeTo(this);
            dialog.setVisible(true);});
            
            panelMesas.add(btnMesa);
       
        }
        panelMesas.revalidate();
        panelMesas.repaint();
    }
    


    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Contenedor = new javax.swing.JPanel();
        Mesas = new javax.swing.JScrollPane();
        Panel_Bajo = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout Panel_BajoLayout = new javax.swing.GroupLayout(Panel_Bajo);
        Panel_Bajo.setLayout(Panel_BajoLayout);
        Panel_BajoLayout.setHorizontalGroup(
            Panel_BajoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        Panel_BajoLayout.setVerticalGroup(
            Panel_BajoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 94, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout ContenedorLayout = new javax.swing.GroupLayout(Contenedor);
        Contenedor.setLayout(ContenedorLayout);
        ContenedorLayout.setHorizontalGroup(
            ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ContenedorLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Mesas, javax.swing.GroupLayout.DEFAULT_SIZE, 723, Short.MAX_VALUE)
                    .addComponent(Panel_Bajo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        ContenedorLayout.setVerticalGroup(
            ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ContenedorLayout.createSequentialGroup()
                .addComponent(Mesas, javax.swing.GroupLayout.DEFAULT_SIZE, 304, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Panel_Bajo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Contenedor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(Contenedor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Contenedor;
    private javax.swing.JScrollPane Mesas;
    private javax.swing.JPanel Panel_Bajo;
    // End of variables declaration//GEN-END:variables
}

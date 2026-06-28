package GUI;

import Logica.Item;
import Logica.MEMO;
import Logica.Mesa;
import Logica.Orden;
import java.awt.Dimension;
import javax.swing.DefaultListModel;


public class Resumen_Mesa extends javax.swing.JPanel {
    private Mesa me;
    private FrmCaja caja;
    double total = 0.0;
    
    public Resumen_Mesa(Mesa m, FrmCaja caja) {
        initComponents();
        this.me = m;
        this.caja = caja;
        int Nmesa = m.Numero;
        MESA_N.setText("MESA Nº: "+ Nmesa);
        calcular_total(me);
        TOTAL.setText("TOTAL :" + total + "$");
        Boton.setText("Liberar");

        DefaultListModel<String> modelo = new DefaultListModel<>();

           for (Orden orden : me.Ordenes) {
               for (Item item : orden.Items)
            modelo.addElement(item.nombre_Item+ "   precio: " + item.getPrecio());
    }

        articulos.setModel(modelo);
    }

    
    public void calcular_total(Mesa tmesa){
        for(Orden orden : tmesa.Ordenes){
            total = total + orden.Total;
        }
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Barra = new javax.swing.JPanel();
        MESA_N = new javax.swing.JLabel();
        IN_ORDEN = new javax.swing.JScrollPane();
        articulos = new javax.swing.JList<>();
        Pboton = new javax.swing.JPanel();
        Boton = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        TOTAL = new javax.swing.JLabel();

        MESA_N.setText("MESA:");

        javax.swing.GroupLayout BarraLayout = new javax.swing.GroupLayout(Barra);
        Barra.setLayout(BarraLayout);
        BarraLayout.setHorizontalGroup(
            BarraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(BarraLayout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addComponent(MESA_N)
                .addContainerGap(326, Short.MAX_VALUE))
        );
        BarraLayout.setVerticalGroup(
            BarraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(BarraLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(MESA_N)
                .addContainerGap(19, Short.MAX_VALUE))
        );

        articulos.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        IN_ORDEN.setViewportView(articulos);

        Boton.setText("ESTADO :");
        Boton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonActionPerformed(evt);
            }
        });

        TOTAL.setText("TOTAL:");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(TOTAL)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(TOTAL)
                .addContainerGap(47, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout PbotonLayout = new javax.swing.GroupLayout(Pboton);
        Pboton.setLayout(PbotonLayout);
        PbotonLayout.setHorizontalGroup(
            PbotonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PbotonLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(Boton, javax.swing.GroupLayout.PREFERRED_SIZE, 239, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        PbotonLayout.setVerticalGroup(
            PbotonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PbotonLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(PbotonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Boton, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(IN_ORDEN)
            .addComponent(Barra, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(Pboton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(Barra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(IN_ORDEN, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Pboton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void BotonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonActionPerformed
        me.Liberar();
        caja.cargarMesas(MEMO.Mesas);
        java.awt.Window ventana = javax.swing.SwingUtilities.getWindowAncestor(this);
        ventana.dispose();
    }//GEN-LAST:event_BotonActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Barra;
    private javax.swing.JButton Boton;
    private javax.swing.JScrollPane IN_ORDEN;
    private javax.swing.JLabel MESA_N;
    private javax.swing.JPanel Pboton;
    private javax.swing.JLabel TOTAL;
    private javax.swing.JList<String> articulos;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}

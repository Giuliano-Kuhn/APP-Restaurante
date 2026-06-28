package GUI;

import Logica.FuncionesSQL;

public class FrmDueño extends javax.swing.JFrame {

 
    public FrmDueño() {
        initComponents();
         
        cargarPedidos();
        cargarFacturacion();
        cargarVersus();
        cargarMasVendidos();
        
        FuncionesSQL It = new FuncionesSQL();        
        I_Totales.setText("Los Ingresos Totales son de: "+ It.IngresosTotales() + " $");
        
        FuncionesSQL T_prom = new FuncionesSQL();        
        Ticket_Prom.setText("El ticket promedio es de: "+ T_prom.TicketPromedio() + " $");
    }


    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Contenedor = new javax.swing.JPanel();
        L_Pedidos = new javax.swing.JLabel();
        CB_Pedidos = new javax.swing.JComboBox<>();
        L_Facturacion = new javax.swing.JLabel();
        CB_Facturacion = new javax.swing.JComboBox<>();
        L_Versus = new javax.swing.JLabel();
        CB_Versus = new javax.swing.JComboBox<>();
        L_MasVendidos = new javax.swing.JLabel();
        CB_MasVendidos = new javax.swing.JComboBox<>();
        Scroll_Pedidos = new javax.swing.JScrollPane();
        T_Pedidos = new javax.swing.JTable();
        Scroll_Facturacion = new javax.swing.JScrollPane();
        T_Facturacion = new javax.swing.JTable();
        Scroll_Versus = new javax.swing.JScrollPane();
        T_Versus = new javax.swing.JTable();
        Scroll_MasVendidos = new javax.swing.JScrollPane();
        T_MasVendidos = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        I_Totales = new javax.swing.JLabel();
        Ticket_Prom = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        L_Pedidos.setText("Pedidos Por:");

        CB_Pedidos.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Hora", "Mesa", "Mozo", "Fecha", "Día de Semana", "Tipo y Día" }));
        CB_Pedidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CB_PedidosActionPerformed(evt);
            }
        });

        L_Facturacion.setText("Facturacion Por:");

        CB_Facturacion.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item", "Mesa", "Mozo", "Fecha", "Categoria" }));
        CB_Facturacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CB_FacturacionActionPerformed(evt);
            }
        });

        L_Versus.setText("Delivery VS Salón:");

        CB_Versus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pedidos", "Facturacion" }));
        CB_Versus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CB_VersusActionPerformed(evt);
            }
        });

        L_MasVendidos.setText("Mas Vendidos Por:");

        CB_MasVendidos.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Items", "Items de Delivery", "Items de Salón", "Categoria" }));
        CB_MasVendidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CB_MasVendidosActionPerformed(evt);
            }
        });

        T_Pedidos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        Scroll_Pedidos.setViewportView(T_Pedidos);

        T_Facturacion.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        Scroll_Facturacion.setViewportView(T_Facturacion);

        T_Versus.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        Scroll_Versus.setViewportView(T_Versus);

        T_MasVendidos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        Scroll_MasVendidos.setViewportView(T_MasVendidos);

        I_Totales.setText("Ingresos Totales :");

        Ticket_Prom.setText("Ticket Promedio: ");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(69, 69, 69)
                .addComponent(I_Totales)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Ticket_Prom)
                .addGap(325, 325, 325))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(31, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(I_Totales)
                    .addComponent(Ticket_Prom))
                .addGap(30, 30, 30))
        );

        javax.swing.GroupLayout ContenedorLayout = new javax.swing.GroupLayout(Contenedor);
        Contenedor.setLayout(ContenedorLayout);
        ContenedorLayout.setHorizontalGroup(
            ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ContenedorLayout.createSequentialGroup()
                .addGroup(ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(ContenedorLayout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addGroup(ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(Scroll_Pedidos, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addComponent(L_Pedidos, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(CB_Pedidos, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(50, 50, 50)
                        .addGroup(ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(L_Facturacion)
                            .addComponent(CB_Facturacion, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(Scroll_Facturacion, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(50, 50, 50)
                        .addGroup(ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(L_Versus)
                            .addComponent(CB_Versus, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(Scroll_Versus, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(50, 50, 50)
                        .addGroup(ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(L_MasVendidos)
                            .addComponent(CB_MasVendidos, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(Scroll_MasVendidos, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap())
        );
        ContenedorLayout.setVerticalGroup(
            ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ContenedorLayout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(CB_Pedidos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(ContenedorLayout.createSequentialGroup()
                        .addGroup(ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(L_Facturacion)
                            .addComponent(L_Versus)
                            .addComponent(L_MasVendidos)
                            .addComponent(L_Pedidos, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(CB_Facturacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(CB_Versus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(CB_MasVendidos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addGroup(ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(Scroll_Pedidos, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(Scroll_Facturacion, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(Scroll_Versus, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(Scroll_MasVendidos, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(97, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Contenedor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Contenedor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void CB_VersusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CB_VersusActionPerformed
        cargarVersus();
    }//GEN-LAST:event_CB_VersusActionPerformed

    private void CB_FacturacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CB_FacturacionActionPerformed
        cargarFacturacion();
    }//GEN-LAST:event_CB_FacturacionActionPerformed

    private void CB_PedidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CB_PedidosActionPerformed
        cargarPedidos();
    }//GEN-LAST:event_CB_PedidosActionPerformed

    private void CB_MasVendidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CB_MasVendidosActionPerformed
        cargarMasVendidos();
    }//GEN-LAST:event_CB_MasVendidosActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> CB_Facturacion;
    private javax.swing.JComboBox<String> CB_MasVendidos;
    private javax.swing.JComboBox<String> CB_Pedidos;
    private javax.swing.JComboBox<String> CB_Versus;
    private javax.swing.JPanel Contenedor;
    private javax.swing.JLabel I_Totales;
    private javax.swing.JLabel L_Facturacion;
    private javax.swing.JLabel L_MasVendidos;
    private javax.swing.JLabel L_Pedidos;
    private javax.swing.JLabel L_Versus;
    private javax.swing.JScrollPane Scroll_Facturacion;
    private javax.swing.JScrollPane Scroll_MasVendidos;
    private javax.swing.JScrollPane Scroll_Pedidos;
    private javax.swing.JScrollPane Scroll_Versus;
    private javax.swing.JTable T_Facturacion;
    private javax.swing.JTable T_MasVendidos;
    private javax.swing.JTable T_Pedidos;
    private javax.swing.JTable T_Versus;
    private javax.swing.JLabel Ticket_Prom;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables

    
    private void cargarPedidos(){

    FuncionesSQL fsql = new FuncionesSQL();

    switch(CB_Pedidos.getSelectedIndex()){

        case 0:
            T_Pedidos.setModel(fsql.PedidosPorHora());
            break;

        case 1:
            T_Pedidos.setModel(fsql.PedidosPorMesa());
            break;

        case 2:
            T_Pedidos.setModel(fsql.PedidosPorMozo());
            break;

        case 3:
            T_Pedidos.setModel(fsql.PedidosPorDia());
            break;

        case 4:
            T_Pedidos.setModel(fsql.PedidosPorDiaSemana());
            break;

        case 5:
            T_Pedidos.setModel(fsql.PedidosPorTipoYDia());
            break;
    }
}
    
    
    private void cargarFacturacion(){

    FuncionesSQL fsql = new FuncionesSQL();

    switch(CB_Facturacion.getSelectedIndex()){

        case 0:
            T_Facturacion.setModel(fsql.FacturacionPorItem());
            break;

        case 1:
            T_Facturacion.setModel(fsql.FacturacionPorMesa());
            break;

        case 2:
            T_Facturacion.setModel(fsql.FacturacionPorMozo());
            break;

        case 3:
            T_Facturacion.setModel(fsql.FacturacionPorDia());
            break;

        case 4:
            T_Facturacion.setModel(fsql.FacturacionPorCategoria());
            break;
    }
}
    
    
    private void cargarVersus(){

    FuncionesSQL fsql = new FuncionesSQL();

    switch(CB_Versus.getSelectedIndex()){

        case 0:
            T_Versus.setModel(fsql.PedidosDeliveryVsSalon());
            break;

        case 1:
            T_Versus.setModel(fsql.FacturacionDeliveryVsSalon());
            break;
    }
}
    
    
    private void cargarMasVendidos(){

    FuncionesSQL fsql = new FuncionesSQL();

    switch(CB_MasVendidos.getSelectedIndex()){

        case 0:
            T_MasVendidos.setModel(fsql.ItemsMasVendidos());
            break;

        case 1:
            T_MasVendidos.setModel(fsql.ItemsMasVendidosDelivery());
            break;

        case 2:
            T_MasVendidos.setModel(fsql.ItemsMasVendidosSalon());
            break;

        case 3:
            T_MasVendidos.setModel(fsql.CategoriasMasVendidas());
            break;
    }
}
    
    
    
    
    
    
    
    
    


}

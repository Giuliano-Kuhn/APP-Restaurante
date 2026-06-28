package Logica;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.DefaultTableModel;

public class FuncionesSQL {
    
    ConexionDB cx = new ConexionDB();
    int ultimoID;
    ResultSet resultado;
    public FuncionesSQL() {
    }
    

    
    public void insert_orden(Orden orden, Mozo mozo) throws SQLException{
        int Cod_mesa = orden.getCOD();
        int DNI_Mozo = mozo.getDNI();
        Double Total = orden.Total;
        try {
            String sql_insert = "INSERT INTO orden(Codigo_mesa, Mozo_DNI, Fecha, Total) VALUES ( ? , ? , current_timestamp(), ? );";
            PreparedStatement PS = cx.conectar().prepareStatement(sql_insert, Statement.RETURN_GENERATED_KEYS);
            PS.setInt(1, Cod_mesa);
            PS.setInt(2, DNI_Mozo);
            PS.setDouble(3, Total);
            PS.executeUpdate();
            resultado = PS.getGeneratedKeys();
            if(resultado.next()){
                ultimoID = resultado.getInt(1);
            }
        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }
        insert_items_orden(orden);
    }
    
    
    public void insert_items_orden(Orden orden) throws SQLException{
        int Cantidad = 1;
        try {   

                
            for(Item it : orden.Items){
                PreparedStatement ps = cx.conectar().prepareStatement("SELECT ID_Item FROM item WHERE (ID_Item = ?)");
                ps.setString(1, String.valueOf(it.ID));
                ResultSet rs = ps.executeQuery();
                    if(rs.next()){
                    int itemID = rs.getInt("ID_Item");         
               
                String sql_insert = "INSERT INTO Items_por_orden (ID_Orden, ID_Item, Cantidad) VALUES (?,?,?);";
                PreparedStatement PS = cx.conectar().prepareStatement(sql_insert);
                        System.out.println(ultimoID);
                PS.setInt(1, ultimoID);
                PS.setInt(2, itemID);
                PS.setInt(3, Cantidad);
                PS.executeUpdate();
                }
            }   
        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
               
     
    public ArrayList<Integer> CargarMesas(ArrayList<Integer> Mesas){

        try {
                try (PreparedStatement ps = cx.conectar().prepareStatement("SELECT * FROM mesa ORDER BY numero_mesa ASC")) {
                    ResultSet rs = ps.executeQuery();
                    while(rs.next()){
                        int aux;
                        aux = rs.getInt("Codigo_mesa");
                        Mesas.add(aux);
                    }   }
            cx.desconectar(); 
        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }

        
        return Mesas;
    }
     
     
     
     
     
    public List<Item> CargarDesayunos(List<Item> Desayunos){
            String nombre_Item;
            int Id;
            String descripcion;
            double precio;
        try {
                try (PreparedStatement ps = cx.conectar().prepareStatement("SELECT * FROM item WHERE ID_Categoria = 1")) {
                    ResultSet rs = ps.executeQuery();
                    while(rs.next()){
                        Id = rs.getInt("ID_Item");
                        nombre_Item = rs.getString("Nombre");
                        descripcion = rs.getString("Descripcion");
                        precio = rs.getDouble("Precio");
                        Item it = new Item(Id,nombre_Item, descripcion, 1, precio);
                        Desayunos.add(it);
                    }   }
            cx.desconectar(); 
        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }

        
        return Desayunos;
    }
     
    public List<Item> CargarBebidas(List<Item> Bebidas){
            String nombre_Item;
            String descripcion;
            double precio;
            int Id;
        try {
                try (PreparedStatement ps = cx.conectar().prepareStatement("SELECT * FROM item WHERE ID_Categoria = 3")) {
                    ResultSet rs = ps.executeQuery();
                    while(rs.next()){
                        Id = rs.getInt("ID_Item");
                        nombre_Item = rs.getString("Nombre");
                        descripcion = rs.getString("Descripcion");
                        precio = rs.getDouble("Precio");
                        Item it = new Item(Id,nombre_Item, descripcion, 1, precio);
                        Bebidas.add(it);
                    }   }
            cx.desconectar(); 
        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }

        
        return Bebidas;
    }
     
    public List<Item> CargarEntradas(List<Item> Entradas){
            String nombre_Item;
            String descripcion;
            double precio;
            int Id;
        try {
                try (PreparedStatement ps = cx.conectar().prepareStatement("SELECT * FROM item WHERE ID_Categoria = 2")) {
                    ResultSet rs = ps.executeQuery();
                    while(rs.next()){
                        Id = rs.getInt("ID_Item");
                        nombre_Item = rs.getString("Nombre");
                        descripcion = rs.getString("Descripcion");
                        precio = rs.getDouble("Precio");
                        Item it = new Item(Id, nombre_Item, descripcion, 1, precio);
                        Entradas.add(it);
                    }   }
            cx.desconectar(); 
        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }

        
        return Entradas;
    }
     
    public List<Item> CargarPastas(List<Item> Pastas){
            String nombre_Item;
            String descripcion;
            double precio;
            int Id;
        try {
                try (PreparedStatement ps = cx.conectar().prepareStatement("SELECT * FROM item WHERE ID_Categoria = 5")) {
                    ResultSet rs = ps.executeQuery();
                    while(rs.next()){
                        Id = rs.getInt("ID_Item");
                        nombre_Item = rs.getString("Nombre");
                        descripcion = rs.getString("Descripcion");
                        precio = rs.getDouble("Precio");
                        Item it = new Item(Id, nombre_Item, descripcion, 1, precio);
                        Pastas.add(it);
                    }   }
            cx.desconectar(); 
        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }

        
        return Pastas;
    }
     
    public List<Item> CargarCarnes(List<Item> Carnes){
            String nombre_Item;
            String descripcion;
            double precio;
            int Id;
        try {
                try (PreparedStatement ps = cx.conectar().prepareStatement("SELECT * FROM item WHERE ID_Categoria = 4")) {
                    ResultSet rs = ps.executeQuery();
                    while(rs.next()){
                        Id = rs.getInt("ID_Item");
                        nombre_Item = rs.getString("Nombre");
                        descripcion = rs.getString("Descripcion");
                        precio = rs.getDouble("Precio");
                        Item it = new Item(Id, nombre_Item, descripcion, 1, precio);
                        Carnes.add(it);
                    }   }
            cx.desconectar(); 
        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }

        
        return Carnes;
    }
     
    public List<Item> CargarGuarniciones(List<Item> Guarniciones){
            String nombre_Item;
            String descripcion;
            double precio;
            int Id;
        try {
                try (PreparedStatement ps = cx.conectar().prepareStatement("SELECT * FROM item WHERE ID_Categoria = 6")) {
                    ResultSet rs = ps.executeQuery();
                    while(rs.next()){
                        Id = rs.getInt("ID_Item");
                        nombre_Item = rs.getString("Nombre");
                        descripcion = rs.getString("Descripcion");
                        precio = rs.getDouble("Precio");
                        Item it = new Item(Id, nombre_Item, descripcion, 1, precio);
                        Guarniciones.add(it);
                    }   }
            cx.desconectar(); 
        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }

        
        return Guarniciones;
    }  
     
    public List<Item> CargarPostres(List<Item> Postres){
            String nombre_Item;
            String descripcion;
            double precio;
            int Id;
        try {
                try (PreparedStatement ps = cx.conectar().prepareStatement("SELECT * FROM item WHERE ID_Categoria = 7")) {
                    ResultSet rs = ps.executeQuery();
                    while(rs.next()){
                        Id = rs.getInt("ID_Item");
                        nombre_Item = rs.getString("Nombre");
                        descripcion = rs.getString("Descripcion");
                        precio = rs.getDouble("Precio");
                        Item it = new Item(Id, nombre_Item, descripcion, 1, precio);
                        Postres.add(it);
                    }   }
            cx.desconectar(); 
        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }

        
        return Postres;
    }
    
    
     
    //BI
    
    public DefaultTableModel PedidosPorDia() {

        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("Día");
        modelo.addColumn("Cantidad");

        try {

            PreparedStatement ps = cx.conectar().prepareStatement(
            "SELECT DATE(Fecha) AS Dia, COUNT(*) AS Cantidad " +
            "FROM orden GROUP BY DATE(Fecha)"
            );

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

             modelo.addRow(new Object[]{
                rs.getDate("Dia"),
                rs.getInt("Cantidad")
            });

        }

        cx.desconectar();

        } catch(SQLException ex){
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }

        return modelo;
    } 
    
    
    public DefaultTableModel PedidosPorHora() {

        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("Hora");
        modelo.addColumn("Cantidad de Pedidos");

        try {

            PreparedStatement ps = cx.conectar().prepareStatement(
                "SELECT HOUR(Fecha) AS Hora, " +
                "COUNT(*) AS Cantidad_Pedidos " +
                "FROM orden " +
                "GROUP BY HOUR(Fecha) " +
                "ORDER BY Hora"
            );

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                modelo.addRow(new Object[]{
                    rs.getInt("Hora"),
                    rs.getInt("Cantidad_Pedidos")
                });
            }

            cx.desconectar();

        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return modelo;
    }
    

    public DefaultTableModel PedidosPorMesa() {

        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("Código de Mesa");
        modelo.addColumn("Cantidad de Pedidos");

        try {

            PreparedStatement ps = cx.conectar().prepareStatement(
                "SELECT Codigo_Mesa, " +
                "COUNT(*) AS Cantidad_Pedidos " +
                "FROM orden " +
                "GROUP BY Codigo_Mesa"
        );

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            
            int mesa = rs.getInt("Codigo_Mesa");

            modelo.addRow(new Object[]{
                (mesa == 0) ? "Delivery" : "Mesa " + mesa,
                rs.getInt("Cantidad_Pedidos")
            });
        }
        cx.desconectar();

        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return modelo;
    }
    
    
    public DefaultTableModel PedidosPorMozo() {

        DefaultTableModel modelo = new DefaultTableModel();
        
        modelo.addColumn("Mozo");
        modelo.addColumn("Cantidad de Pedidos");

        try {

            PreparedStatement ps = cx.conectar().prepareStatement(
                "SELECT p.Nombre, " +
                "COUNT(*) AS Cantidad_Pedidos " +
                "FROM orden o " +
                "INNER JOIN personal p ON o.Mozo_DNI = p.DNI " +
                "WHERE p.ID_Rol = 2 " +
                "GROUP BY p.DNI, p.Nombre " +
                "ORDER BY Cantidad_Pedidos DESC"
            );

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                modelo.addRow(new Object[]{
                    rs.getString("Nombre"),
                    rs.getInt("Cantidad_Pedidos")
                });
            }
            
            cx.desconectar();   
        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }
        return modelo;
    }
    
    
    public DefaultTableModel FacturacionPorDia() {

        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("Día");
        modelo.addColumn("Facturación");

        try {

            PreparedStatement ps = cx.conectar().prepareStatement(
                "SELECT DATE(Fecha) AS Dia, " +
                "SUM(Total) AS Facturacion " +
                "FROM orden " +
                "GROUP BY DATE(Fecha)"
            );

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                modelo.addRow(new Object[]{
                    rs.getDate("Dia"),
                    rs.getDouble("Facturacion")
                });
            }

            cx.desconectar();
        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }
       return modelo;
    }
    
    
    public DefaultTableModel FacturacionPorMozo() {

        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("Mozo");
        modelo.addColumn("Total Vendido");

        try {

            PreparedStatement ps = cx.conectar().prepareStatement(
                "SELECT p.Nombre, " +
                "SUM(o.Total) AS Total_Vendido " +
                "FROM orden o " +
                "INNER JOIN personal p ON o.Mozo_DNI = p.DNI " +
                "WHERE p.ID_Rol = 2 " +
                "GROUP BY p.DNI, p.Nombre " +
                "ORDER BY Total_Vendido DESC"
            );

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

             modelo.addRow(new Object[]{
                    rs.getString("Nombre"),
                    rs.getDouble("Total_Vendido")
                });
            }

            cx.desconectar();
            
        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }
        return modelo;
    }
  
    
    public DefaultTableModel PedidosDeliveryVsSalon() {

        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("Tipo de Pedido");
        modelo.addColumn("Cantidad de Pedidos");

        try {

            PreparedStatement ps = cx.conectar().prepareStatement(
                "SELECT " +
                "CASE " +
                "WHEN Codigo_Mesa = 0 THEN 'Delivery' " +
                "ELSE 'Salón' " +
                "END AS Tipo_Pedido, " +
                "COUNT(*) AS Cantidad_Pedidos " +
                "FROM orden " +
                "GROUP BY Tipo_Pedido"
            );

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                modelo.addRow(new Object[]{
                    rs.getString("Tipo_Pedido"),
                    rs.getInt("Cantidad_Pedidos")
                });
            }

            cx.desconectar();
            
        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }
        return modelo;
    }
    
    
    public DefaultTableModel FacturacionDeliveryVsSalon() {

        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("Tipo de Pedido");
        modelo.addColumn("Facturación");

        try {

            PreparedStatement ps = cx.conectar().prepareStatement(
                "SELECT " +
                "CASE " +
                "WHEN Codigo_Mesa = 0 THEN 'Delivery' " +
                "ELSE 'Salón' " +
                "END AS Tipo_Pedido, " +
                "SUM(Total) AS Facturacion " +
                "FROM orden " +
                "GROUP BY Tipo_Pedido"
            );

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                modelo.addRow(new Object[]{
                    rs.getString("Tipo_Pedido"),
                    rs.getDouble("Facturacion")
                });

            }

            cx.desconectar();

        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }

        return modelo;
    }
    
    
    public DefaultTableModel FacturacionPorMesa() {

        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("Mesa");
        modelo.addColumn("Facturación");

        try {

            PreparedStatement ps = cx.conectar().prepareStatement(
                "SELECT Codigo_Mesa, " +
                "SUM(Total) AS Facturacion " +
                "FROM orden " +
                "GROUP BY Codigo_Mesa " +
                "ORDER BY Facturacion DESC"
            );

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                int mesa = rs.getInt("Codigo_Mesa");

                modelo.addRow(new Object[]{
                    (mesa == 0) ? "Delivery" : "Mesa " + mesa,
                    rs.getDouble("Facturacion")
                });
            }

            cx.desconectar();
        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }
        return modelo;
    }
    
    
    public DefaultTableModel PedidosPorTipoYDia() {

        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("Día");
        modelo.addColumn("Tipo de Pedido");
        modelo.addColumn("Cantidad de Pedidos");

        try {

            PreparedStatement ps = cx.conectar().prepareStatement(
                "SELECT DATE(Fecha) AS Dia, " +
                "CASE " +
                "WHEN Codigo_Mesa = 0 THEN 'Delivery' " +
                "ELSE 'Local' " +
                "END AS Tipo_Pedido, " +
                "COUNT(*) AS Cantidad_Pedidos " +
                "FROM orden " +
                "GROUP BY DATE(Fecha), Tipo_Pedido " +
                "ORDER BY Dia, Tipo_Pedido"
            );

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                modelo.addRow(new Object[]{
                    rs.getDate("Dia"),
                    rs.getString("Tipo_Pedido"),
                    rs.getInt("Cantidad_Pedidos")
                });
            }
            cx.desconectar();
        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }
        return modelo;
    }
     
    
    public double TicketPromedio() {

        double ticketPromedio = 0;

        try {

            PreparedStatement ps = cx.conectar().prepareStatement(
                "SELECT AVG(Total) AS Ticket_Promedio " +
                "FROM orden"
            );

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                ticketPromedio = rs.getDouble("Ticket_Promedio");
            }

            cx.desconectar();
        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }
        return ticketPromedio;
    }
    
    
    public DefaultTableModel PedidosPorDiaSemana() {

        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("Día de la Semana");
        modelo.addColumn("Cantidad de Pedidos");

        try {

            PreparedStatement ps = cx.conectar().prepareStatement(
                "SELECT " +
                "CASE DAYOFWEEK(Fecha) " +
                "WHEN 2 THEN 'Lunes' " +
                "WHEN 3 THEN 'Martes' " +
                "WHEN 4 THEN 'Miércoles' " +
                "WHEN 5 THEN 'Jueves' " +
                "WHEN 6 THEN 'Viernes' " +
                "WHEN 7 THEN 'Sábado' " +
                "WHEN 1 THEN 'Domingo' " +
                "END AS Dia_Semana, " +
                "COUNT(*) AS Cantidad " +
                "FROM orden " +
                "GROUP BY DAYOFWEEK(Fecha) " +
                "ORDER BY CASE DAYOFWEEK(Fecha) " +
                "WHEN 2 THEN 1 " +
                "WHEN 3 THEN 2 " +
                "WHEN 4 THEN 3 " +
                "WHEN 5 THEN 4 " +
                "WHEN 6 THEN 5 " +
                "WHEN 7 THEN 6 " +
                "WHEN 1 THEN 7 " +
                "END"
            );

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                modelo.addRow(new Object[]{
                    rs.getString("Dia_Semana"),
                    rs.getInt("Cantidad")
                });
            }
            cx.desconectar();
        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }
        return modelo;
    }
    
    
    public DefaultTableModel ItemsMasVendidos() {

        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("Nombre del Item");
        modelo.addColumn("Cantidad Vendida");

        try {

            PreparedStatement ps = cx.conectar().prepareStatement(
                "SELECT i.Nombre, " +
                "SUM(io.Cantidad) AS Cantidad_Vendida " +
                "FROM Items_por_Orden io " +
                "JOIN Item i ON io.ID_Item = i.ID_Item " +
                "GROUP BY i.Nombre " +
                "ORDER BY Cantidad_Vendida DESC"
            );

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                modelo.addRow(new Object[]{
                    rs.getString("Nombre"),
                    rs.getInt("Cantidad_Vendida")
                });
            }
            cx.desconectar();
        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }
        return modelo;
    }
    
    
    public DefaultTableModel FacturacionPorItem() {

        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("Nombre del Item");
        modelo.addColumn("Total Generado");

        try {

            PreparedStatement ps = cx.conectar().prepareStatement(
                "SELECT i.Nombre, " +
                "SUM(io.Cantidad * i.Precio) AS Total_Generado " +
                "FROM Items_por_Orden io " +
                "JOIN Item i ON io.ID_Item = i.ID_Item " +
                "GROUP BY i.Nombre " +
                "ORDER BY Total_Generado DESC"
            );

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                modelo.addRow(new Object[]{
                    rs.getString("Nombre"),
                    rs.getDouble("Total_Generado")
                });
            }
            cx.desconectar();
        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }
        return modelo;
    }
    
    
    public DefaultTableModel CategoriasMasVendidas() {

        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("Categoría");
        modelo.addColumn("Cantidad Vendida");

        try {

            PreparedStatement ps = cx.conectar().prepareStatement(
                "SELECT c.Nombre, " +
                "SUM(io.Cantidad) AS Cantidad_Vendida " +
                "FROM Items_por_Orden io " +
                "JOIN Item i ON io.ID_Item = i.ID_Item " +
                "JOIN Categoria c ON i.ID_Categoria = c.ID_Categoria " +
                "GROUP BY c.Nombre " +
                "ORDER BY Cantidad_Vendida DESC"
            );

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                modelo.addRow(new Object[]{
                    rs.getString("Nombre"),
                    rs.getInt("Cantidad_Vendida")
                });
            }
            cx.desconectar();
        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }
        return modelo;
    }
    
    
    public DefaultTableModel FacturacionPorCategoria() {

        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("Categoría");
        modelo.addColumn("Facturación");

        try {

            PreparedStatement ps = cx.conectar().prepareStatement(
                "SELECT c.Nombre, " +
                "SUM(io.Cantidad * i.Precio) AS Facturacion " +
                "FROM Items_por_Orden io " +
                "JOIN Item i ON io.ID_Item = i.ID_Item " +
                "JOIN Categoria c ON i.ID_Categoria = c.ID_Categoria " +
                "GROUP BY c.Nombre"
            );

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                modelo.addRow(new Object[]{
                    rs.getString("Nombre"),
                    rs.getDouble("Facturacion")
                });
            }
            cx.desconectar();
        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }
        return modelo;
    }
   
   
    public DefaultTableModel ItemsMasVendidosDelivery() {

        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("Nombre del Item");
        modelo.addColumn("Cantidad Vendida");

        try {

            PreparedStatement ps = cx.conectar().prepareStatement(
                "SELECT i.Nombre, " +
                "SUM(io.Cantidad) AS Cantidad " +
                "FROM Orden o " +
                "JOIN Items_por_Orden io ON o.ID_Orden = io.ID_Orden " +
                "JOIN Item i ON io.ID_Item = i.ID_Item " +
                "WHERE o.Codigo_Mesa = 0 " +
                "GROUP BY i.Nombre " +
                "ORDER BY Cantidad DESC"
            );

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                modelo.addRow(new Object[]{
                    rs.getString("Nombre"),
                    rs.getInt("Cantidad")
                });
            }

            cx.desconectar();

        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }

        return modelo;
    }
     
    
    public DefaultTableModel ItemsMasVendidosSalon() {

        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("Nombre del Item");
        modelo.addColumn("Cantidad Vendida");

        try {

            PreparedStatement ps = cx.conectar().prepareStatement(
                "SELECT i.Nombre, " +
                "SUM(io.Cantidad) AS Cantidad " +
                "FROM Orden o " +
                "JOIN Items_por_Orden io ON o.ID_Orden = io.ID_Orden " +
                "JOIN Item i ON io.ID_Item = i.ID_Item " +
                "WHERE o.Codigo_Mesa <> 0 " +
                "GROUP BY i.Nombre " +
                "ORDER BY Cantidad DESC"
            );

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                modelo.addRow(new Object[]{
                    rs.getString("Nombre"),
                    rs.getInt("Cantidad")
                });
            }

            cx.desconectar();

        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }

        return modelo;
    }
    
    
    public double IngresosTotales() {

        double ingresos = 0;

        try {

            PreparedStatement ps = cx.conectar().prepareStatement(
                "SELECT SUM(Total) AS Ingresos_Totales FROM Orden"
            );

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                ingresos = rs.getDouble("Ingresos_Totales");
            }
            
            cx.desconectar();
        } catch (SQLException ex) {
            Logger.getLogger(FuncionesSQL.class.getName()).log(Level.SEVERE, null, ex);
        }
        return ingresos;
    }        
}

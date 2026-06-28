package Logica_Programa;

import Logica.FuncionesSQL;
import Logica.Item;
import Logica.Mozo;
import Logica.MEMO;
import Logica.Orden;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Generar_Orden_BACK {
    private Double Total = 0.0;
    
    public void Crear_Orden(List<Item> T_Pedidos, int code, int N_mesa) throws SQLException{
        System.out.println("antes de crear la orden Local");            //DEBUG para ubicar en que parte se esta ejecutando
        System.out.println(MEMO.List_Ordenes);                    //DEBUG muestra la lista completa de ordenes
       
        for(Item Item : T_Pedidos){
             Total = Total + Item.precio; 
        }

        Orden orden = new Orden(T_Pedidos, 0, code, N_mesa, Total);          //Crea una orden con la lista de items T_Pedidos, el estado de la orden y el numero de mesa
        System.out.println("Orden creada Local");                       //DEBUG 
        Encolar_Orden(orden, MEMO.List_Ordenes);                //llama a Encolar_Orden
        Mozo Mozo = Asignar_mozo(orden);                                    //llama a Asignar_mozo
        Insertar_Orden_BD(orden, Mozo);
        MEMO.Mesas.get(N_mesa-1).add_Orden(orden);
        GUI.GUI_MANAGER.refrescarTodo();
    }
    
    
    
    public void Crear_OrdenDelivery(List<Item> T_Pedidos, String nombre, String apellido, String direccion) throws SQLException{
        System.out.println("antes de crear la orden Delivery");            //DEBUG para ubicar en que parte se esta ejecutando
        System.out.println(MEMO.List_Ordenes);                    //DEBUG muestra la lista completa de ordenes
       
        for(Item Item : T_Pedidos){
             Total = Total + Item.precio; 
        }

        Orden orden = new Orden(T_Pedidos, 0, Total, nombre, apellido, direccion);          //Crea una orden con la lista de items T_Pedidos, el estado de la orden y los datos del cliente
        System.out.println("Orden creada Delivery");                       //DEBUG 
        Encolar_Orden(orden, MEMO.List_Ordenes);                //llama a Encolar_Orden
        Mozo delivery = MEMO.Delivery.get(0);
        Insertar_Orden_BD(orden, delivery);
        GUI.GUI_MANAGER.refrescarTodo();
    }
    
    
    
    public void Encolar_Orden(Orden orden, List <Orden> List_Ordenes) throws SQLException{
        //System.out.println("encolacion de Orden");                //DEBUG
        MEMO.List_Ordenes.add(orden);                           //Se añade la orden creada a la lista de ordenes
        System.out.println("Lista de Ordenes despues");           //DEBUG
        System.out.println(MEMO.List_Ordenes);                    //DEBUG
    }
    
    public Mozo Asignar_mozo(Orden orden) throws SQLException{
        Mozo Menor = MEMO.Mozos.get(0);                         //Se toma al primer mozo de la lista de mozos activa como el menor
        //System.out.println("++++++++++++++++++++++++++++");         //DEBUG
        //System.out.println(Menor.getNombre() + "   "+ Menor.N_mesas);    //DEBUG muestra el nombre y numero de mesa del menor, en este caso el primer mozo de la lista
        for(Mozo N_m : MEMO.Mozos){                             //Itera la lista de Mozos para ver quien tiene la menor cantidad de mesas
            if(N_m.N_mesas < Menor.N_mesas){
                Menor = N_m;
            }
        }
        //System.out.println("El menor es:" + Menor.getNombre() + " Nº de mesas antes " + Menor.N_mesas);    //DEBUG
               System.out.println(Menor.Mozo_Ordenes);                                               //DEBUG muestra las ordenes correspondientes al mozo que es el de menor mesas
        Menor.N_mesas = Menor.N_mesas+1;                        //Se suma 1 al numero de mesas del mozo
        Menor.Mozo_Ordenes.add(orden);                          //Se añade la orden a la lista de ordenes al mozo correspondiente
        //System.out.println("El menor es:" + Menor.getNombre() + " Nº de mesas actual " + Menor.N_mesas);   //DEBUG
               // System.out.println(Menor.Mozo_Ordenes);                                                 //DEBUG
        return Menor;
    } 
    
    public void Insertar_Orden_BD( Orden orden, Mozo personal){
        FuncionesSQL fsql = new FuncionesSQL();
        try {
            fsql.insert_orden(orden, personal);
        } catch (SQLException ex) {
            Logger.getLogger(Generar_Orden_BACK.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void Crear_OrdenViaMozo(List<Item> T_Pedidos, int code, int N_mesa, int DNI) throws SQLException {
        System.out.println("antes de crear la orden via Mozo");            //DEBUG para ubicar en que parte se esta ejecutando
        System.out.println(MEMO.List_Ordenes);                    //DEBUG muestra la lista completa de ordenes
       
        for(Item Item : T_Pedidos){
             Total = Total + Item.precio; 
        }

        Orden orden = new Orden(T_Pedidos, 0, code, N_mesa, Total);          //Crea una orden con la lista de items T_Pedidos, el estado de la orden y el numero de mesa
        System.out.println("Orden creada via mozo");                       //DEBUG 
        Encolar_Orden(orden, MEMO.List_Ordenes);                //llama a Encolar_Orden
        Mozo mozo = via_mozo(orden, DNI);                                    //llama a Asignar_mozo
        Insertar_Orden_BD(orden, mozo);
        MEMO.Mesas.get(N_mesa-1).add_Orden(orden);
        GUI.GUI_MANAGER.refrescarTodo();
    }
        
    public Mozo via_mozo(Orden orden, int DNI) throws SQLException{                
            Mozo mozo = MEMO.Mozos.get(0);
            for(Mozo N_m : MEMO.Mozos){                             //Itera la lista de Mozos para ver quien tiene la menor cantidad de mesas
                if (N_m.getDNI() == DNI) {
                    mozo = N_m;
                }
            }                                     
        mozo.N_mesas = mozo.N_mesas+1;                    
        mozo.Mozo_Ordenes.add(orden);
        return mozo;
    }    
}

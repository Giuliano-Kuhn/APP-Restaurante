package Logica;

import GUI.FrmCaja;
import GUI.FrmChefs;
import GUI.FrmMozos;
import java.util.LinkedList;
import java.util.List;

public class MEMO { //Esta clase se crea para mantener las Listas 
        public static List<Orden> List_Ordenes;
        public static List<Mozo> Mozos;
        public static List<Mozo> Delivery;
        public static List<Mesa> Mesas;
        public static FrmChefs frmchefs;
        public static FrmMozos frmmozos;
        public static FrmCaja frmcaja;

    public static void iniciarlizarListas() { 
        Mozo mozo1 = new Mozo(16520122,"Maria", "Balmaceda");    //Se crean Mozos simulando que iniciaron sesion en el sistema
        Mozo mozo2 = new Mozo(22411714,"Jose", "Lerda");
        Mozo mozo3 = new Mozo(33455213,"Juan", "Rodriguez");
        Mozo delivery = new Mozo(44456751, "Martin","Reich");
        Mozos.add(mozo1);                               //Se añaden los mozos creados a la Lista de mozos activos
        Mozos.add(mozo2);
        Mozos.add(mozo3);
        Delivery.add(delivery);
        Creacion_de_Mesas();
    }
    
    public static void CrearListas(){
        List_Ordenes = new LinkedList<>();              //inicializa las listas
        Mozos = new LinkedList<>();
        Mesas = new LinkedList<>();
        Delivery = new LinkedList<>();
    }
    
    public static void MostrarLISTA(){
       System.out.println(List_Ordenes);
    }
    
    public static void Creacion_de_Mesas(){
        for (int i = 0; i < 20; i++) {
            Mesa mesa = new Mesa(i+1);
            Mesas.add(mesa);
            //System.out.println(Mesas.get(i).Numero);
        }
    }
}

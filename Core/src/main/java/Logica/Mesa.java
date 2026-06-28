package Logica;

import java.util.LinkedList;
import java.util.List;

public class Mesa {
    public int Numero;
    public List<Orden> Ordenes = new LinkedList<>();
    
    
    public Mesa(int Numero){                       
        this.Numero = Numero;   
    }
    
    public void add_Orden(Orden orden){
        Ordenes.add(orden);
    }
    
    public void MostrarOrdenes(){
        for ( Orden orden : Ordenes) {
            System.out.println(orden);
        }
    }
    
    public Orden return_orden(int n){
        return Ordenes.get(n);
    }
    
    public void Liberar(){
        for(Orden o : Ordenes){
            for(Orden mo : MEMO.List_Ordenes){
                if (mo.COD == o.COD) {
                    MEMO.List_Ordenes.remove(mo);
                }
            }
            
            for(Mozo mozo : MEMO.Mozos){
                for(Orden omozo : mozo.Mozo_Ordenes){
                    if (omozo.COD == o.COD) {
                        mozo.Mozo_Ordenes.remove(omozo);
                    }
                }
            }
        }
        Ordenes.clear();
        GUI.GUI_MANAGER.refrescarTodo();
    }
}

package Logica;

import java.util.List;

public class Orden {
    public List<Item> Items;
    public int Estado;
    public int Mesa;
    public int COD;
    public Double Total;
    public String Nombre;
    public String Apellido;
    public String Direccion;

    public Orden(List<Item> Items, int Estado, int Codigo, int Mesa, double Total) {
        this.Items = Items;
        this.COD = Codigo;
        this.Estado = Estado;   //0 = preprarando  1 = lista
        this.Mesa = Mesa;
        this.Total = Total;
    }

    public Orden(List<Item> Items, int Estado, Double Total, String Nombre, String Apellido, String Direccion) {
        this.Items = Items;
        this.Estado = Estado;
        this.Total = Total;
        this.Nombre = Nombre;
        this.Apellido = Apellido;
        this.Direccion = Direccion;
    }
    
    

    public List<Item> getItems() {
        return Items;
    }

    public int getEstado() {
        return Estado;
    }

    public int getMesa() {
        return Mesa;
    }
    
    public void setEstado(int i) {
        Estado = i;
    }
    
    public int getCOD(){
       return COD;
    }
    
}

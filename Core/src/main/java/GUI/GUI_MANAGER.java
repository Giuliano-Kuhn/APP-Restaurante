package GUI;

import GUI.FrmCaja;
import GUI.FrmChefs;
import GUI.FrmDueño;
import GUI.FrmMozos;
import Logica.MEMO;

public class GUI_MANAGER {

    public static FrmDueño dueño;
    public static FrmMozos mozos;
    public static FrmCaja caja;
    public static FrmChefs chefs;

    public static void iniciar() {

        java.awt.EventQueue.invokeLater(() -> {

            dueño = new FrmDueño();
            dueño.setVisible(true);
            dueño.setLocationRelativeTo(null);

            mozos = new FrmMozos();
            mozos.setVisible(true);
            mozos.setLocationRelativeTo(null);

            caja = new FrmCaja();
            caja.setVisible(true);
            caja.setLocationRelativeTo(null);

            chefs = new FrmChefs();
            chefs.setVisible(true);
            chefs.setLocationRelativeTo(null);
        });
    }
    
    
    public static void refrescarTodo() {

        if (mozos != null) {
            mozos.actualizarMozos(MEMO.Mozos);
        }

        if (caja != null) {
            caja.cargarMesas(MEMO.Mesas);
        }

        if (chefs != null) {
            chefs.actualizarOrdenes_Listo(MEMO.List_Ordenes);
            chefs.actualizarOrdenes_Preparando(MEMO.List_Ordenes);
        }
    }
}

        
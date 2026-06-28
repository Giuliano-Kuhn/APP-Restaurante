package Logica_Web;

import Logica.Menu;
import Logica.FuncionesSQL;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet(name = "Iniciar_Orden", urlPatterns = {"/Iniciar_Orden"})
public class Iniciar_Orden extends HttpServlet {
    public Menu menuM; //Declara una instancia de la clase Menu 
    public List menu;  //Declara una Lista para el menu
    private ArrayList<Integer> mesas = new ArrayList<>(); // Este arreglo lo que hace es simular una consulta a una base de datos para ver los codigos existentes de mesas
    private boolean verificacion_codigo;
    private int codigo;
    private int dni;
    private int N_Mesa;
    private String tipo;
    
    @Override   //Sobreescrime el metodo doGet
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
            tipo = request.getParameter("TipoPedido");
            if ("Local".equals(tipo)) {
                Local(request, response);
            }else if("Delivery".equals(tipo)){
                Delivery(request, response);
            }else if("Mozo".equals(tipo)){
                Mozo(request, response);
            } 
    }
    public void Mozo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException{
        String Codigo = request.getParameter("COD");    //se trae del formulario anterior el codigo(COD) que se introduzco y se lo asigna a la variable Codigo para un mejor manejo y legibilidad
        String DNI = request.getParameter("mozo");
        System.out.println("el dni es: "+ DNI);
        
        if (Codigo == null || Codigo.trim().isEmpty() || DNI == null || DNI.trim().isEmpty()) {
            response.sendRedirect("Mozos.jsp?error=Debe ingresar el código de mesa y seleccionar el Mozo");
            return;
        }
        
        codigo = Integer.parseInt(Codigo);              //Se pasa a int la varable Codigo para una comparacion futura
        dni = Integer.parseInt(DNI);
        
        if (codigo <= 0) {
            response.sendRedirect("Mozos.jsp?error=Código de mesa inválido");
            return;
        }        
        
        
        verificacion_codigo = Verificar_Codigo(mesas);       //Se llama al metodo Verificar_Codigo() y el resultado se lo asigna a la variable
        if(verificacion_codigo){                        //Se consulta si el codigo es valido
            Recuperar_Menu();                           
            HttpSession misesion = request.getSession();//Se trae la sesion Actual
            misesion.setAttribute("Menu", menu);        //Guarda en la sesion el menu
            misesion.setAttribute("Nmesa",N_Mesa);      //Guarda en la sesion el numero de mesa
            misesion.setAttribute("TipoPedido", "Mozo");
            misesion.setAttribute("DNI", dni);
            misesion.setAttribute("COD",codigo);
            Mostrar_Menu(request, response);            //llama a Mostrar_Menu()
        }    
    }

    public void Local(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException{
        String Codigo = request.getParameter("COD");    //se trae del formulario anterior el codigo(COD) que se introduzco y se lo asigna a la variable Codigo para un mejor manejo y legibilidad
        
        if (Codigo == null || Codigo.trim().isEmpty()) {
            response.sendRedirect("index.jsp?error=Debe ingresar un código de mesa");
            return;
        }
        
        codigo = Integer.parseInt(Codigo);              //Se pasa a int la varable Codigo para una comparacion futura
        
        if (codigo <= 0) {
            response.sendRedirect("index.jsp?error=Código de mesa inválido");
            return;
        }        
        
        
        verificacion_codigo = Verificar_Codigo(mesas);       //Se llama al metodo Verificar_Codigo() y el resultado se lo asigna a la variable
        if(verificacion_codigo){                        //Se consulta si el codigo es valido
            Recuperar_Menu();                           
            HttpSession misesion = request.getSession();//Se trae la sesion Actual
            misesion.setAttribute("Menu", menu);        //Guarda en la sesion el menu
            misesion.setAttribute("Nmesa",N_Mesa);      //Guarda en la sesion el numero de mesa
            misesion.setAttribute("TipoPedido", "Local");
            misesion.setAttribute("COD",codigo);
            Mostrar_Menu(request, response);            //llama a Mostrar_Menu()
        }    
    }
    
    public void Delivery(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException{
            Recuperar_Menu();                           
            HttpSession misesion = request.getSession();//Se trae la sesion Actual
            misesion.setAttribute("Menu", menu);        //Guarda en la sesion datos necesarios
            misesion.setAttribute("Nombre", request.getParameter("Nombre"));
            misesion.setAttribute("Apellido", request.getParameter("Apellido"));
            misesion.setAttribute("Direccion", request.getParameter("Direccion"));
            misesion.setAttribute("TipoPedido", "Delivery");
            Mostrar_Menu(request, response);            //llama a Mostrar_Menu()        
    }
    
    public boolean Verificar_Codigo(ArrayList<Integer> mesas){
       boolean verificacion_codigo = false;
       FuncionesSQL fsql = new FuncionesSQL();
       fsql.CargarMesas(mesas);
       for(int i = 0; i < mesas.size(); i++){  
           if(mesas.get(i).equals(codigo)){  //compara para ver si existe el codigo en el arreglo de mesas
               verificacion_codigo = true;
               N_Mesa = i;
               break;
            }
        }
        return verificacion_codigo;//devuelve el valor de verificacion_codigo
    }
     

   public void Recuperar_Menu(){
        menuM = new Menu(); //crea un objeto para poder acceder al menu 
        menu = menuM.Menu;  //Se asigna a la variable menu, el menu del local
    }
   
   public void Mostrar_Menu(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
            try {
                response.sendRedirect("MostrarMenu.jsp");
            } catch (IOException ex) {
                processRequest(request, response);
            }
    }
   
       protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>ERROR</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1> Ocurrió un error en iniciar la orden </h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }   
}

     






//<%@page import="Logica.Mozo"%>
<%@page import="java.util.List"%>
<%@page import="Logica.MEMO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
        <h1>MENÚ Mozos</h1>
          <%--Inyeccion de codigo java en el HTML del JSP--%>
        <% 
           
                for(Mozo mozo : MEMO.Mozos){                              //Itera la lista MENU
                    String nombre = mozo.getNombre();
                    String apellido = mozo.getApellido();
                    int DNI = mozo.getDNI();
        %>
        <form action="Iniciar_Orden" method="GET"> 
           <p><input type="radio" name="mozo" value= "<%=DNI%>"> <b><%= nombre %>   <%= apellido%> --------------- DNI: <%= DNI %></b></p>
            <p> </p>  
            <p> </p>  
             <%  } %>
             <p><label>Codigo de Mesa:</label></p> <input type="number" name="COD"><%--input numerico con nombre "COD"--%>
             <input type="hidden" name="TipoPedido" value="Mozo">
            <button type="submit"> Enviar</button>
        </form>
    </body>
</html>

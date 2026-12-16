<%-- 
    Document   : mostrarUsuarios
    Created on : 15 dic 2026, 1:57:19 p. m.
    Author     : user
--%>

<%@page import="java.util.List"%>
<%@page import="logica.Usuarios"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Mostrar Usuarios</title>
    </head>
    <body>
        <h1>Lista de usuarios registrados</h1>
         <%
             List<Usuarios> listaUsuarios = (List<Usuarios>) request.getSession().getAttribute("listaUsuarios");
             if (listaUsuarios == null || listaUsuarios.isEmpty()) {
         %>
            <p>No hay usuarios registrados.</p>
         <%
             } else {
                 int contador = 1;
                 for (Usuarios usu : listaUsuarios){
         %>
            <p><b>Usuario Nº <%=contador%></b></p>
            <p>Id: <%=usu.getId()%></p>
            <p>Dni: <%=usu.getDni()%></p>
            <p>Nombre: <%=usu.getNombre()%></p>
            <p>Apellido: <%=usu.getApellido()%></p>
            <p>Telefono: <%=usu.getTelefono()%></p>
            <p>--------------------------------</p>
            <%contador +=1;%>
        
        <%       }
             }
        %>
    </body>
</html>

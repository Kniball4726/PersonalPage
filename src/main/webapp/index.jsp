<%-- 
    Document   : index
    Created on : 14 dic 2026, 8:54:03 a. m.
    Author     : Gregory
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Datos del cliente</h1>
        <form action="svUsuarios" method="POST">
            <p><label>Id: </label><input type="text" name="id"></p>
            <p><label>Dni: </label><input type="text" name="dni"></p>
            <p><label>Nombre: </label><input type="text" name="nombre"></p>
            <p><label>Apellido: </label><input type="text" name="apellido"></p>
            <p><label>Telefono: </label><input type="text" name="telefono"></p>
            <button type="submit">Enviar</button>
        </form>
        
        <h1>Ver lista de usuarios</h1>
        <p>Para ver los datos de los usuarios haga click</p>
        <form action="svUsuarios" method="GET">
            <button type="submit">Ver usuarios</button>
        </form>
    </body>
</html>

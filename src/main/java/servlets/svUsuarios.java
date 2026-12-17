package servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;

import logica.Controladora;
import logica.Usuarios;



@WebServlet(name = "svUsuarios", urlPatterns = {"/svUsuarios"})
public class svUsuarios extends HttpServlet {
    private final Controladora control;

    public svUsuarios() {
        this(new Controladora());
    }

    svUsuarios(Controladora control) {
        this.control = control;
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       
        }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession misession = request.getSession();
        
        List<Usuarios> listaUsuarios = control.verUsuarios();
        misession.setAttribute("listaUsuarios", listaUsuarios);
        response.sendRedirect("mostrarUsuarios.jsp");
        
        
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
            
            request.setCharacterEncoding("UTF-8");
            String dni = request.getParameter("dni");
            String nombre = request.getParameter("nombre");
            String apellido = request.getParameter("apellido");
            String telefono = request.getParameter("telefono");
            
            Usuarios usu = new Usuarios();
            usu.setDni(dni);
            usu.setNombre(nombre);
            usu.setApellido(apellido);
            usu.setTelefono(telefono);
            
            control.crearUsuario(usu);
            response.sendRedirect("index.jsp?registrado=ok");
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }
}

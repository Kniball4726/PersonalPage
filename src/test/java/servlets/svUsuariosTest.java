package servlets;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import logica.Controladora;
import logica.Usuarios;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class svUsuariosTest {

    @Mock
    private Controladora control;

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private HttpSession session;

    private svUsuarios servlet;

    @BeforeEach
    void setUp() {
        servlet = new svUsuarios(control);
    }

    @Test
    void doPostCreatesUserFromFormAndRedirects() throws Exception {
        when(request.getParameter("dni")).thenReturn("12345678");
        when(request.getParameter("nombre")).thenReturn("Maria");
        when(request.getParameter("apellido")).thenReturn("Lopez");
        when(request.getParameter("telefono")).thenReturn("+54 11 5555-1234");

        servlet.doPost(request, response);

        ArgumentCaptor<Usuarios> userCaptor = ArgumentCaptor.forClass(Usuarios.class);
        verify(request).setCharacterEncoding("UTF-8");
        verify(control).crearUsuario(userCaptor.capture());
        verify(response).sendRedirect("index.jsp?registrado=ok");

        Usuarios user = userCaptor.getValue();
        assertEquals("12345678", user.getDni());
        assertEquals("Maria", user.getNombre());
        assertEquals("Lopez", user.getApellido());
        assertEquals("+54 11 5555-1234", user.getTelefono());
    }

    @Test
    void doGetStoresUsersInSessionAndRedirectsToList() throws Exception {
        List<Usuarios> users = List.of(new Usuarios(1, "12345678", "Maria", "Lopez", "555"));
        when(request.getSession()).thenReturn(session);
        when(control.verUsuarios()).thenReturn(users);

        servlet.doGet(request, response);

        verify(session).setAttribute("listaUsuarios", users);
        verify(response).sendRedirect("mostrarUsuarios.jsp");
    }
}

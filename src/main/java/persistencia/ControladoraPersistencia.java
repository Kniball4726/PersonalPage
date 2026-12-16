/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import java.util.List;
import logica.Usuarios;

/**
 *
 * @author user
 */
public class ControladoraPersistencia {
    
    UsuariosJpaController usuJpa = new UsuariosJpaController();
    
    public void crearUsuario(Usuarios usu){
        usuJpa.create(usu);
    }
    
    public List<Usuarios> verUsuarios(){
        return usuJpa.findUsuariosEntities(0, 0);
    }
}

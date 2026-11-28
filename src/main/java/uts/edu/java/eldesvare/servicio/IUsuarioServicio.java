package uts.edu.java.eldesvare.servicio;

import java.util.List;
import uts.edu.java.eldesvare.modelo.CambioClave;
import uts.edu.java.eldesvare.modelo.Usuario;

public interface IUsuarioServicio {
    // Los métodos que devuelven String devuelven null si todo salió bien, o el mensaje de error
    String cambiarClave(String nombreUsuario, CambioClave datos);
    List<Usuario> listar();
    Usuario buscarPorId(int id);
    String crear(Usuario usuario);
    String actualizar(Usuario usuario);
    void eliminar(int id);
}
package uts.edu.java.eldesvare.servicio;

import java.util.List;
import uts.edu.java.eldesvare.modelo.TipoUsuario;

public interface ITipoUsuarioServicio {
    List<TipoUsuario> listar();
    void guardar(TipoUsuario grupo);
    TipoUsuario buscarPorId(int id);
    void eliminar(int id);
}
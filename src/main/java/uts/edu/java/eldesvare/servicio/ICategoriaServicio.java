package uts.edu.java.eldesvare.servicio;

import java.util.List;
import uts.edu.java.eldesvare.modelo.Categoria;

public interface ICategoriaServicio {
    List<Categoria> listar();
    void guardar(Categoria categoria);
    Categoria buscarPorId(int id);
    void eliminar(int id);
}
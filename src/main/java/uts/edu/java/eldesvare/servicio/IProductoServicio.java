package uts.edu.java.eldesvare.servicio;

import java.util.List;
import uts.edu.java.eldesvare.modelo.Producto;

public interface IProductoServicio {
    List<Producto> listar();
    void guardar(Producto producto);
    Producto buscarPorId(int codigo);
    boolean existe(int codigo);
    void eliminar(int codigo);
    List<Producto> listarStockBajo(int limite);
}
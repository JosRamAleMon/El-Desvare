package uts.edu.java.eldesvare.servicio;

import java.util.List;
import uts.edu.java.eldesvare.modelo.Proveedor;

public interface IProveedorServicio {
    List<Proveedor> listar();
    void guardar(Proveedor proveedor);
    Proveedor buscarPorId(int nit);
    boolean existe(int nit);
    void eliminar(int nit);
}
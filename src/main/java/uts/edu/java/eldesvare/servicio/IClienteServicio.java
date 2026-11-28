package uts.edu.java.eldesvare.servicio;

import java.util.List;
import uts.edu.java.eldesvare.modelo.Cliente;

public interface IClienteServicio {
    List<Cliente> listar();
    void guardar(Cliente cliente);
    Cliente buscarPorId(int cedula);
    boolean existe(int cedula);
    void eliminar(int cedula);
}
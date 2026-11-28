package uts.edu.java.eldesvare.servicio;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uts.edu.java.eldesvare.modelo.Cliente;
import uts.edu.java.eldesvare.repositorio.ClienteRepositorio;

@Service
public class ClienteServicio implements IClienteServicio {

    @Autowired
    private ClienteRepositorio clienteRepositorio;

    @Override
    public List<Cliente> listar() {
        return clienteRepositorio.findAll();
    }

    @Override
    public void guardar(Cliente cliente) {
        clienteRepositorio.save(cliente);
    }

    @Override
    public Cliente buscarPorId(int cedula) {
        return clienteRepositorio.findById(cedula).orElse(null);
    }

    @Override
    public boolean existe(int cedula) {
        return clienteRepositorio.existsById(cedula);
    }

    @Override
    public void eliminar(int cedula) {
        clienteRepositorio.deleteById(cedula);
    }
}
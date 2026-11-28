package uts.edu.java.eldesvare.servicio;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uts.edu.java.eldesvare.modelo.Proveedor;
import uts.edu.java.eldesvare.repositorio.ProveedorRepositorio;

@Service
public class ProveedorServicio implements IProveedorServicio {

    @Autowired
    private ProveedorRepositorio proveedorRepositorio;

    @Override
    public List<Proveedor> listar() {
        return proveedorRepositorio.findAll();
    }

    @Override
    public void guardar(Proveedor proveedor) {
        proveedorRepositorio.save(proveedor);
    }

    @Override
    public Proveedor buscarPorId(int nit) {
        return proveedorRepositorio.findById(nit).orElse(null);
    }

    @Override
    public boolean existe(int nit) {
        return proveedorRepositorio.existsById(nit);
    }

    @Override
    public void eliminar(int nit) {
        proveedorRepositorio.deleteById(nit);
    }
}
package uts.edu.java.eldesvare.servicio;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uts.edu.java.eldesvare.modelo.Categoria;
import uts.edu.java.eldesvare.repositorio.CategoriaRepositorio;

@Service
public class CategoriaServicio implements ICategoriaServicio {

    @Autowired
    private CategoriaRepositorio categoriaRepositorio;

    @Override
    public List<Categoria> listar() {
        return categoriaRepositorio.findAll();
    }

    @Override
    public void guardar(Categoria categoria) {
        categoriaRepositorio.save(categoria);
    }

    @Override
    public Categoria buscarPorId(int id) {
        return categoriaRepositorio.findById(id).orElse(null);
    }

    @Override
    public void eliminar(int id) {
        categoriaRepositorio.deleteById(id);
    }
}
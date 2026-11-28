package uts.edu.java.eldesvare.servicio;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uts.edu.java.eldesvare.modelo.TipoUsuario;
import uts.edu.java.eldesvare.repositorio.TipoUsuarioRepositorio;

@Service
public class TipoUsuarioServicio implements ITipoUsuarioServicio {

    @Autowired
    private TipoUsuarioRepositorio tipoUsuarioRepositorio;

    @Override
    public List<TipoUsuario> listar() {
        return tipoUsuarioRepositorio.findAll();
    }

    @Override
    public void guardar(TipoUsuario grupo) {
        tipoUsuarioRepositorio.save(grupo);
    }

    @Override
    public TipoUsuario buscarPorId(int id) {
        return tipoUsuarioRepositorio.findById(id).orElse(null);
    }

    @Override
    public void eliminar(int id) {
        tipoUsuarioRepositorio.deleteById(id);
    }
}
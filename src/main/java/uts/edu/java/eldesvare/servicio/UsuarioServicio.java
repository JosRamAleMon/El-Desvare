package uts.edu.java.eldesvare.servicio;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import uts.edu.java.eldesvare.modelo.CambioClave;
import uts.edu.java.eldesvare.modelo.Usuario;
import uts.edu.java.eldesvare.repositorio.UsuarioRepositorio;

@Service
public class UsuarioServicio implements IUsuarioServicio {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public String cambiarClave(String nombreUsuario, CambioClave datos) {
        Usuario usuario = usuarioRepositorio.findByNombreUsuario(nombreUsuario);

        if (!passwordEncoder.matches(datos.getClaveActual(), usuario.getClave())) {
            return "La clave actual no es correcta.";
        }
        if (datos.getClaveNueva().length() < 6) {
            return "La clave nueva debe tener al menos 6 caracteres.";
        }
        if (!datos.getClaveNueva().equals(datos.getClaveConfirmar())) {
            return "La confirmación no coincide con la clave nueva.";
        }
        if (datos.getClaveNueva().equals(datos.getClaveActual())) {
            return "La clave nueva debe ser diferente a la actual.";
        }

        usuario.setClave(passwordEncoder.encode(datos.getClaveNueva()));
        usuarioRepositorio.save(usuario);
        return null;
    }

    @Override
    public List<Usuario> listar() {
        return usuarioRepositorio.findAll();
    }

    @Override
    public Usuario buscarPorId(int id) {
        return usuarioRepositorio.findById(id).orElse(null);
    }

    @Override
    public String crear(Usuario usuario) {
        if (usuarioRepositorio.findByNombreUsuario(usuario.getNombreUsuario()) != null) {
            return "Ya existe un usuario con ese nombre.";
        }
        if (usuario.getClave() == null || usuario.getClave().length() < 6) {
            return "La clave debe tener al menos 6 caracteres.";
        }
        usuario.setClave(passwordEncoder.encode(usuario.getClave()));
        usuarioRepositorio.save(usuario);
        return null;
    }

    @Override
    public String actualizar(Usuario usuario) {
        Usuario original = usuarioRepositorio.findById(usuario.getIdUsuario()).orElse(null);
        if (original == null) {
            return "El usuario no existe.";
        }
        if (usuario.getClave() == null || usuario.getClave().isBlank()) {
            // Clave vacía: se conserva la que ya tenía
            usuario.setClave(original.getClave());
        } else {
            if (usuario.getClave().length() < 6) {
                return "La clave debe tener al menos 6 caracteres.";
            }
            usuario.setClave(passwordEncoder.encode(usuario.getClave()));
        }
        usuarioRepositorio.save(usuario);
        return null;
    }

    @Override
    public void eliminar(int id) {
        usuarioRepositorio.deleteById(id);
    }
}